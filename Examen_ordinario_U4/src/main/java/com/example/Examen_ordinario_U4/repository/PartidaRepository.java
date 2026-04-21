package com.example.Examen_ordinario_U4.repository;

import com.example.Examen_ordinario_U4.entity.Partida;
import com.example.Examen_ordinario_U4.entity.Jugador;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PartidaRepository extends JpaRepository<Partida, Long> {
    List<Partida> findByJugadorOrderByFechaDesc(Jugador jugador);
}