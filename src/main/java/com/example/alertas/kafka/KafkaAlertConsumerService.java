package com.example.alertas.kafka;

import com.example.alertas.dto.AlertaDTO;
import com.example.alertas.entity.AlertaEntity;
import com.example.alertas.repository.AlertaRepository;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.transaction.annotation.Transactional;

@Service
public class KafkaAlertConsumerService {

    private static final Logger logger = LoggerFactory.getLogger(KafkaAlertConsumerService.class);
    private final AlertaRepository alertaRepository;

    public KafkaAlertConsumerService(AlertaRepository alertaRepository) {
        this.alertaRepository = alertaRepository;
    }

    @Transactional
    // Escucha el tópico "alertas" (el input para este microservicio)
    @KafkaListener(topics = "${app.kafka.topic.input}", groupId = "grupo-alertas-db")
    public void consume(AlertaDTO alertaDto) {
        logger.info("Alerta recibida para el paciente: {}", alertaDto.getNombrePaciente());

        // Mapeo de DTO a Entidad
        AlertaEntity entity = new AlertaEntity();
        entity.setNombrePaciente(alertaDto.getNombrePaciente());
        entity.setHabitacion(alertaDto.getHabitacion());
        entity.setColorAlerta(alertaDto.getColorAlerta());
        entity.setSignosVitales(alertaDto.getSignosVitales());
        entity.setEstado(alertaDto.getEstado());
        entity.setFechaHoraRegistro(alertaDto.getFechaHoraRegistro());

        // Persistencia en Oracle Cloud
        alertaRepository.save(entity);

        logger.info("Alerta guardada exitosamente en la base de datos.");
    }
}
