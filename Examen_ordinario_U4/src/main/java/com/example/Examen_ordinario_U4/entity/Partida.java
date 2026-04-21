package com.example.Examen_ordinario_U4.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.List;

public class Partida {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime fecha;

    @Enumerated(EnumType.STRING)
    private EstadoPartida estado;

    @ManyToOne
    @JoinColumn(name = "jugador_id")
    private Jugador jugador;

    private Double apuesta;

    @OneToMany(mappedBy = "partida")
    private List<Tiro> tiros;

    public Partida() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDateTime getFecha() { return fecha; }
    public void setFecha(LocalDateTime fecha) { this.fecha = fecha; }

    public EstadoPartida getEstado() { return estado; }
    public void setEstado(EstadoPartida estado) { this.estado = estado; }

    public Jugador getJugador() { return jugador; }
    public void setJugador(Jugador jugador) { this.jugador = jugador; }

    public Double getApuesta() { return apuesta; }
    public void setApuesta(Double apuesta) { this.apuesta = apuesta; }

    public List<Tiro> getTiros() { return tiros; }
    public void setTiros(List<Tiro> tiros) { this.tiros = tiros; }

}
