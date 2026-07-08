package com.example.alertas.controller;

import com.example.alertas.entity.AlertaEntity;
import com.example.alertas.repository.AlertaRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/alertas")
public class AlertaController {

    private final AlertaRepository repository;

    public AlertaController(AlertaRepository repository) {
        this.repository = repository;
    }

    // GET: Listar todas las alertas
    @GetMapping
    public List<AlertaEntity> getAllAlertas() {
        return repository.findAll();
    }

    // GET: Buscar una alerta por ID
    @GetMapping("/{id}")
    public ResponseEntity<AlertaEntity> getAlertaById(@PathVariable Long id) {
        return repository.findById(id).map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST: Crear una nueva alerta manualmente
    @PostMapping
    public AlertaEntity createAlerta(@RequestBody AlertaEntity alerta) {
        return repository.save(alerta);
    }

    // PUT: Actualizar el estado o cualquier campo de una alerta existente
    @PutMapping("/{id}")
    public ResponseEntity<AlertaEntity> updateAlerta(@PathVariable Long id,
            @RequestBody AlertaEntity alertaDetails) {
        return repository.findById(id).map(alertaExistente -> {

            // Solo actualizamos si el valor viene en el JSON (no es null)
            if (alertaDetails.getEstado() != null) {
                alertaExistente.setEstado(alertaDetails.getEstado());
            }
            if (alertaDetails.getColorAlerta() != null) {
                alertaExistente.setColorAlerta(alertaDetails.getColorAlerta());
            }
       
            AlertaEntity updatedAlerta = repository.save(alertaExistente);
            return ResponseEntity.ok(updatedAlerta);
        }).orElse(ResponseEntity.notFound().build());
    }
    // DELETE: Eliminar una alerta
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAlerta(@PathVariable Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}
