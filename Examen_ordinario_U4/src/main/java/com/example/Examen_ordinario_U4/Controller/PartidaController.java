package com.example.Examen_ordinario_U4.Controller;

import com.example.Examen_ordinario_U4.dto.PartidaRequestDTO;
import com.example.Examen_ordinario_U4.dto.RecargaDTO;
import com.example.Examen_ordinario_U4.entity.*;
import com.example.Examen_ordinario_U4.services.JuegoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

public class PartidaController {

    @Autowired
    private JuegoService juegoService;

    @PostMapping("/iniciar-partida")
    public ResponseEntity<Partida> iniciarPartida(@RequestBody PartidaRequestDTO dto) {
        Partida partida = juegoService.iniciarPartida(dto.getJugadorId(), dto.getApuesta());
        return ResponseEntity.ok(partida);
    }

    @PostMapping("/realizar-tiro/{partidaId}")
    public ResponseEntity<Tiro> realizarTiro(@PathVariable Long partidaId) {
        Tiro tiro = juegoService.realizarTiro(partidaId);
        return ResponseEntity.ok(tiro);
    }

    @PostMapping("/finalizar-partida/{partidaId}")
    public ResponseEntity<Partida> finalizarPartidaManual(@PathVariable Long partidaId) {
        Partida partida = juegoService.finalizarPartidaManual(partidaId);
        return ResponseEntity.ok(partida);
    }

    @PostMapping("/recargar-saldo")
    public ResponseEntity<Jugador> recargarSaldo(@RequestBody RecargaDTO dto) {
        Jugador jugador = juegoService.recargarSaldo(dto.getJugadorId(), dto.getMonto());
        return ResponseEntity.ok(jugador);
    }

    @GetMapping("/historial/{jugadorId}")
    public ResponseEntity<List<Partida>> obtenerHistorialPartidas(@PathVariable Long jugadorId) {
        List<Partida> historial = juegoService.obtenerHistorialPartidas(jugadorId);
        return ResponseEntity.ok(historial);
    }
}
