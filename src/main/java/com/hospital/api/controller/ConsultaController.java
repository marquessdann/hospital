package com.hospital.api.controller;

import com.hospital.api.entity.Consulta;
import com.hospital.api.entity.Medico;
import com.hospital.api.entity.Paciente;
import com.hospital.api.entity.StatusConsulta;
import com.hospital.api.repository.ConsultaRepository;
import com.hospital.api.repository.MedicoRepository;
import com.hospital.api.repository.PacienteRepository;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("/api/consultas")
public class ConsultaController {

    private final ConsultaRepository consultaRepository;
    private final PacienteRepository pacienteRepository;
    private final MedicoRepository medicoRepository;

    public ConsultaController(ConsultaRepository consultaRepository,
                               PacienteRepository pacienteRepository,
                               MedicoRepository medicoRepository) {
        this.consultaRepository = consultaRepository;
        this.pacienteRepository = pacienteRepository;
        this.medicoRepository = medicoRepository;
    }

    @GetMapping
    public List<Consulta> listar() {
        return consultaRepository.findAll();
    }

    @GetMapping("/{id}")
    public Consulta buscar(@PathVariable Long id) {
        return consultaRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Consulta não encontrada"));
    }

    @PostMapping
    public Consulta criar(@Valid @RequestBody ConsultaRequest request) {
        Paciente paciente = pacienteRepository.findById(request.pacienteId())
                .orElseThrow(() -> new NoSuchElementException("Paciente não encontrado"));
        Medico medico = medicoRepository.findById(request.medicoId())
                .orElseThrow(() -> new NoSuchElementException("Médico não encontrado"));

        Consulta consulta = new Consulta();
        consulta.setPaciente(paciente);
        consulta.setMedico(medico);
        consulta.setDataHora(request.dataHora());
        consulta.setObservacoes(request.observacoes());
        return consultaRepository.save(consulta);
    }

    @PutMapping("/{id}/status")
    public Consulta atualizarStatus(@PathVariable Long id, @RequestParam StatusConsulta status) {
        Consulta consulta = consultaRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Consulta não encontrada"));
        consulta.setStatus(status);
        return consultaRepository.save(consulta);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        consultaRepository.deleteById(id);
    }
}
