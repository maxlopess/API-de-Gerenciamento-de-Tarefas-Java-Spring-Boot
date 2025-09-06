package com.maxlopes.spring_trabalho_backend.repository;

import com.maxlopes.spring_trabalho_backend.model.Tarefa;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TarefaRepository extends JpaRepository<Tarefa, Long> {
}
