package com.gerenciador.tarefas.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.gerenciador.tarefas.exception.ResourceNotFoundException;
import com.gerenciador.tarefas.model.Tarefa;
import com.gerenciador.tarefas.repository.TarefaRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(TarefaController.class)
public class TarefaControllerTest {
    @Autowired
    private MockMvc mockMvc;
    
    @Autowired
    private ObjectMapper objectMapper;
    
    @MockBean
    private TarefaRepository tarefaRepository;
    
    @Test
    public void testCriarTarefa() throws Exception {
        Tarefa tarefa = new Tarefa();
        tarefa.setNome("Tarefa Prova");
        tarefa.setDataEntrega(LocalDate.of(2023, 12, 31));
        tarefa.setResponsavel("Fulano de Tal - 1234567");
        
        when(tarefaRepository.save(any(Tarefa.class))).thenReturn(tarefa);
        
        mockMvc.perform(post("/tarefas")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(tarefa)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.nome").value("Tarefa Prova"))
                .andExpect(jsonPath("$.dataEntrega").value("2023-12-31"))
                .andExpect(jsonPath("$.responsavel").value("Fulano de Tal - 1234567"));
    }
    
    @Test
    public void testListarTarefas() throws Exception {
        Tarefa tarefa1 = new Tarefa();
        tarefa1.setId(1L);
        tarefa1.setNome("Tarefa Prova");
        tarefa1.setDataEntrega(LocalDate.of(2023, 12, 31));
        tarefa1.setResponsavel("Fulano de Tal - 1234567");
        
        Tarefa tarefa2 = new Tarefa();
        tarefa2.setId(2L);
        tarefa2.setNome("Outra Tarefa");
        tarefa2.setDataEntrega(LocalDate.of(2023, 11, 15));
        tarefa2.setResponsavel("Ciclano Silva");
        
        when(tarefaRepository.findAll()).thenReturn(Arrays.asList(tarefa1, tarefa2));
        
        mockMvc.perform(get("/tarefas"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].nome").value("Tarefa Prova"))
                .andExpect(jsonPath("$[0].responsavel").value("Fulano de Tal - 1234567"))
                .andExpect(jsonPath("$[1].nome").value("Outra Tarefa"));
    }
    
    @Test
    public void testBuscarTarefaPorId() throws Exception {
        Tarefa tarefa = new Tarefa();
        tarefa.setId(1L);
        tarefa.setNome("Tarefa Prova");
        tarefa.setDataEntrega(LocalDate.of(2023, 12, 31));
        tarefa.setResponsavel("Fulano de Tal - 1234567");
        
        when(tarefaRepository.findById(1L)).thenReturn(Optional.of(tarefa));
        
        mockMvc.perform(get("/tarefas/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nome").value("Tarefa Prova"))
                .andExpect(jsonPath("$.dataEntrega").value("2023-12-31"))
                .andExpect(jsonPath("$.responsavel").value("Fulano de Tal - 1234567"));
    }
    
    @Test
    public void testAtualizarTarefa() throws Exception {
        Tarefa tarefaExistente = new Tarefa();
        tarefaExistente.setId(1L);
        tarefaExistente.setNome("Tarefa Antiga");
        tarefaExistente.setDataEntrega(LocalDate.of(2023, 10, 15));
        tarefaExistente.setResponsavel("Fulano de Tal - 1234567");
        
        Tarefa tarefaAtualizada = new Tarefa();
        tarefaAtualizada.setId(1L);
        tarefaAtualizada.setNome("Tarefa Prova Atualizada");
        tarefaAtualizada.setDataEntrega(LocalDate.of(2023, 12, 31));
        tarefaAtualizada.setResponsavel("Fulano de Tal - 1234567");
        
        when(tarefaRepository.findById(1L)).thenReturn(Optional.of(tarefaExistente));
        when(tarefaRepository.save(any(Tarefa.class))).thenReturn(tarefaAtualizada);
        
        mockMvc.perform(put("/tarefas/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(tarefaAtualizada)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nome").value("Tarefa Prova Atualizada"))
                .andExpect(jsonPath("$.dataEntrega").value("2023-12-31"));
    }
    
    @Test
    public void testRemoverTarefa() throws Exception {
        Tarefa tarefa = new Tarefa();
        tarefa.setId(1L);
        tarefa.setNome("Tarefa Prova");
        
        when(tarefaRepository.findById(1L)).thenReturn(Optional.of(tarefa));
        doNothing().when(tarefaRepository).delete(any(Tarefa.class));
        
        mockMvc.perform(delete("/tarefas/1"))
                .andExpect(status().isNoContent());
        
        verify(tarefaRepository, times(1)).delete(any(Tarefa.class));
    }
    
    @Test
    public void testTarefaNaoEncontrada() throws Exception {
        when(tarefaRepository.findById(99L)).thenReturn(Optional.empty());
        
        mockMvc.perform(get("/tarefas/99"))
                .andExpect(status().isNotFound());
                
        mockMvc.perform(put("/tarefas/99")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(new Tarefa("Tarefa Inexistente", LocalDate.now(), "Teste"))))
                .andExpect(status().isNotFound());
                
        mockMvc.perform(delete("/tarefas/99"))
                .andExpect(status().isNotFound());
    }
}