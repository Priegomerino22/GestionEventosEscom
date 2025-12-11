package com.ipn.mx.gestioneventosescom.features.evento.repository;

import com.ipn.mx.gestioneventosescom.core.domain.Evento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EventoRepository extends JpaRepository<Evento, Long> {
    // no necesitas escribir nada más, JpaRepository ya trae CRUD
}
