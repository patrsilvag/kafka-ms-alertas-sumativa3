package com.example.alertas.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "ALERTAS_MEDICAS")
@Data
public class AlertaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombrePaciente;
    private String habitacion;
    private String colorAlerta;
    private String signosVitales;
    private String estado;
    private LocalDateTime fechaHoraRegistro;
}
