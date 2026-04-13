package com.example.demo_experiencia;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/experiencias")
@CrossOrigin(origins = "*")
public class ExperienciaController {

    private final ExperienciaService service;

    public ExperienciaController(ExperienciaService service) {
        this.service = service;
    }

   
    @PostMapping
    public Experiencia crear(@RequestBody Experiencia exp) {
        return service.crear(exp);
    }


    @GetMapping
    public List<Experiencia> listar() {
        return service.listarTodas();
    }

  
    @GetMapping("/{id}")
    public ResponseEntity<Experiencia> buscar(@PathVariable Long id) {
        return service.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<Experiencia> actualizar(@PathVariable Long id,
                                                   @RequestBody Experiencia exp) {
        try {
            return ResponseEntity.ok(service.actualizar(id, exp));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}