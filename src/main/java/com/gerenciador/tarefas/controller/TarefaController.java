package com.gerenciador.tarefas.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import com.gerenciador.tarefas.model.Tarefa;
import com.gerenciador.tarefas.repository.TarefaRepository;
import com.gerenciador.tarefas.exception.ResourceNotFoundException;
import java.util.List;

@RestController
@RequestMapping("/tarefas")
public class TarefaController {
    
    private static final String ENTITY_NAME = "Tarefa";

    @Autowired
    private TarefaRepository tarefaRepository;
    
    // Criar tarefa
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Tarefa criarTarefa(@RequestBody Tarefa tarefa) {
        return tarefaRepository.save(tarefa);
    }
    
    // Listar todas as tarefas
    @GetMapping
    public List<Tarefa> listarTarefas() {
        return tarefaRepository.findAll();
    }
    
    // Buscar tarefa por ID
    @GetMapping("/{id}")
    public Tarefa buscarTarefaPorId(@PathVariable Long id) {
        return tarefaRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException(ENTITY_NAME, "id", id));
    }
    
    // Atualizar tarefa
    @PutMapping("/{id}")
    public Tarefa atualizarTarefa(@PathVariable Long id, @RequestBody Tarefa tarefaAtualizada) {
        return tarefaRepository.findById(id)
            .map(tarefaExistente -> {
                tarefaExistente.setNome(tarefaAtualizada.getNome());
                tarefaExistente.setDataEntrega(tarefaAtualizada.getDataEntrega());
                tarefaExistente.setResponsavel(tarefaAtualizada.getResponsavel());
                return tarefaRepository.save(tarefaExistente);
            })
            .orElseThrow(() -> new ResourceNotFoundException(ENTITY_NAME, "id", id));
    }
    
    // Remover tarefa
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void removerTarefa(@PathVariable Long id) {
        Tarefa tarefa = tarefaRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException(ENTITY_NAME, "id", id));
        tarefaRepository.delete(tarefa);
    }
}