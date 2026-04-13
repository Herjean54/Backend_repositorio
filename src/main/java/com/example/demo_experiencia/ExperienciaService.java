package com.example.demo_experiencia;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ExperienciaService {

    private final ExperienciaRepository repository;

    public ExperienciaService(ExperienciaRepository repository) {
        this.repository = repository;
    }

    public Experiencia crear(Experiencia exp) {
        return repository.save(exp);
    }

    public List<Experiencia> listarTodas() {
        return repository.findAll();
    }

    public Optional<Experiencia> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public Experiencia actualizar(Long id, Experiencia nuevo) {
        return repository.findById(id).map(e -> {
            e.setEmpresa(nuevo.getEmpresa());
            e.setCargo(nuevo.getCargo());
            e.setDescripcion(nuevo.getDescripcion());
            e.setAnioInicio(nuevo.getAnioInicio());
            e.setAnioFin(nuevo.getAnioFin());
            return repository.save(e);
        }).orElseThrow(() -> new RuntimeException("Experiencia no encontrada con id: " + id));
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}
