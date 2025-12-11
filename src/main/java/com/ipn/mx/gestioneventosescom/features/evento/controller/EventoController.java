package com.ipn.mx.gestioneventosescom.features.evento.controller;

import com.ipn.mx.gestioneventosescom.core.domain.Evento;
import com.ipn.mx.gestioneventosescom.features.evento.service.EventoService;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/eventos")   // http://localhost:8080/api/v1/eventos
@CrossOrigin(origins = "http://localhost:4200")
@RequiredArgsConstructor             // inyecta el service por constructor
public class EventoController {

    private final EventoService service;

    // ================== PING SENCILLO PARA PRUEBAS ==================
    // http://localhost:8080/api/v1/eventos/ping
    @GetMapping("/ping")
    public Map<String, String> ping() {
        Map<String, String> respuesta = new HashMap<>();
        respuesta.put("mensaje", "API de eventos funcionando correctamente");
        return respuesta;
    }

    // ================== LISTAR TODOS ==================
    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<Evento> listaEventos() {
        return service.listarTodos();
    }

    // ================== MOSTRAR UNO POR ID ==================
    @GetMapping("/{id}")
    public ResponseEntity<?> mostrarEvento(@PathVariable Long id) {

        Evento e = null;
        Map<String, Object> respuesta = new HashMap<>();

        try {
            e = service.buscarPorId(id).orElse(null);
        } catch (DataAccessException ex) {
            respuesta.put("mensaje", "Error al realizar la consulta en la base de datos");
            respuesta.put("error",
                    ex.getMessage().concat(" : ")
                            .concat(ex.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(respuesta, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        if (e == null) {
            respuesta.put("mensaje", "El evento con ID ".concat(id.toString())
                    .concat(" no existe en la base de datos"));
            return new ResponseEntity<>(respuesta, HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(e, HttpStatus.OK);
    }

    // ================== CREAR ==================
    @PostMapping
    public ResponseEntity<?> crearEvento(@RequestBody Evento evento) {

        Evento e;
        Map<String, Object> respuesta = new HashMap<>();

        try {
            e = service.guardar(evento);
        } catch (DataAccessException ex) {
            respuesta.put("mensaje", "Error al insertar el evento en la base de datos");
            respuesta.put("error",
                    ex.getMessage().concat(" : ")
                            .concat(ex.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(respuesta, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        respuesta.put("mensaje", "El evento ha sido creado con éxito");
        respuesta.put("evento", e);
        return new ResponseEntity<>(respuesta, HttpStatus.CREATED);
    }

    // ================== ACTUALIZAR ==================
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizarEvento(@PathVariable Long id,
                                              @RequestBody Evento datos) {

        Map<String, Object> respuesta = new HashMap<>();
        Evento existente = service.buscarPorId(id).orElse(null);

        if (existente == null) {
            respuesta.put("mensaje", "No se puede actualizar, el evento con ID "
                    .concat(id.toString()).concat(" no existe"));
            return new ResponseEntity<>(respuesta, HttpStatus.NOT_FOUND);
        }

        try {
            existente.setNombre(datos.getNombre());
            existente.setDescripcion(datos.getDescripcion());
            existente.setFechaInicio(datos.getFechaInicio());
            existente.setFechaTermino(datos.getFechaTermino());

            Evento eActualizado = service.guardar(existente);

            respuesta.put("mensaje", "El evento ha sido actualizado con éxito");
            respuesta.put("evento", eActualizado);
            return new ResponseEntity<>(respuesta, HttpStatus.CREATED);
        } catch (DataAccessException ex) {
            respuesta.put("mensaje", "Error al actualizar el evento en la base de datos");
            respuesta.put("error",
                    ex.getMessage().concat(" : ")
                            .concat(ex.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(respuesta, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // ================== ELIMINAR ==================
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarEvento(@PathVariable Long id) {

        Map<String, Object> respuesta = new HashMap<>();

        try {
            service.eliminar(id);
        } catch (DataAccessException ex) {
            respuesta.put("mensaje", "Error al eliminar el evento en la base de datos");
            respuesta.put("error",
                    ex.getMessage().concat(" : ")
                            .concat(ex.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(respuesta, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        respuesta.put("mensaje", "El evento ha sido eliminado con éxito");
        return new ResponseEntity<>(respuesta, HttpStatus.OK);
    }
}
