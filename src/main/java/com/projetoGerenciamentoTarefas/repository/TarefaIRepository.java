package com.projetoGerenciamentoTarefas.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projetoGerenciamentoTarefas.entities.Tarefa;

public interface TarefaIRepository extends JpaRepository<Tarefa, Long> {

}
