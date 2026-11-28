package com.rinconsur.backend.controller;

import com.rinconsur.backend.model.Registro;
import com.rinconsur.backend.repository.RegistroRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/registros")
@CrossOrigin(origins = "*")
public class RegistroController {

    private final RegistroRepository repository;

    public RegistroController(RegistroRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Registro> listarTodos() {
        return repository.findAll();
    }

    @PostMapping
    public Registro crearRegistro(@RequestBody Registro registro) {
        registro.setId(null);
        return repository.save(registro);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Registro> actualizarSalida(@PathVariable Integer id, @RequestBody Registro datos) {
        return repository.findById(id)
                .map(reg -> {
                    reg.setAccesoSalidaId(datos.getAccesoSalidaId());
                    reg.setCheckOut(datos.getCheckOut());
                    reg.setCompro(datos.getCompro());
                    return ResponseEntity.ok(repository.save(reg));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarRegistro(@PathVariable Integer id) {
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
