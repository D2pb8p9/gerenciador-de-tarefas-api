package com.gerenciador.tarefas.repository;

import com.gerenciador.tarefas.model.Tarefa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TarefaRepository extends JpaRepository<Tarefa, Long> {
    // Métodos CRUD básicos são herdados do JpaRepository
    // findAll(), findById(), save(), deleteById(), etc.
}