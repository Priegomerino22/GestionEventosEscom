package com.ipn.mx.gestioneventosescom.features.evento.service;

import com.ipn.mx.gestioneventosescom.core.domain.Evento;
import com.ipn.mx.gestioneventosescom.features.evento.repository.EventoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class EventoService {

    private final EventoRepository repository;

    public List<Evento> listarTodos() {
        return repository.findAll();
    }

    public Optional<Evento> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public Evento guardar(Evento evento) {
        return repository.save(evento);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}
