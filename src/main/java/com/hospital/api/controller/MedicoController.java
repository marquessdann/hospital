package com.hospital.api.controller;

import com.hospital.api.entity.Medico;
import com.hospital.api.repository.MedicoRepository;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("/api/medicos")
public class MedicoController {

    private final MedicoRepository repository;

    public MedicoController(MedicoRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Medico> listar() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Medico buscar(@PathVariable Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Médico não encontrado"));
    }

    @PostMapping
    public Medico criar(@Valid @RequestBody Medico medico) {
        return repository.save(medico);
    }

    @PutMapping("/{id}")
    public Medico atualizar(@PathVariable Long id, @Valid @RequestBody Medico dados) {
        Medico medico = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Médico não encontrado"));
        medico.setNome(dados.getNome());
        medico.setEspecialidade(dados.getEspecialidade());
        medico.setCrm(dados.getCrm());
        return repository.save(medico);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        repository.deleteById(id);
    }
}
