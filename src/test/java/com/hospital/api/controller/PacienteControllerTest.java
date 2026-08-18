package com.hospital.api.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.hospital.api.entity.Paciente;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class PacienteControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void deveCriarEListarPaciente() throws Exception {
        Paciente paciente = new Paciente();
        paciente.setNome("Maria Silva");
        paciente.setCpf("12345678900");
        paciente.setDataNascimento(LocalDate.of(1990, 5, 10));
        paciente.setTelefone("11999999999");

        mockMvc.perform(post("/api/pacientes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(paciente)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nome").value("Maria Silva"));

        mockMvc.perform(get("/api/pacientes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].cpf").value("12345678900"));
    }

    @Test
    void deveRetornar404ParaPacienteInexistente() throws Exception {
        mockMvc.perform(get("/api/pacientes/9999"))
                .andExpect(status().isNotFound());
    }
}
