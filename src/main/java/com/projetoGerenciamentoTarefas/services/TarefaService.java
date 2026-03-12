package com.projetoGerenciamentoTarefas.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.projetoGerenciamentoTarefas.entities.Tarefa;
import com.projetogerenciamentodetarefas.repositoy.TarefaRepository;

@Service

public class TarefaService {

private final TarefaRepository tarefaRepository;
	
	public TarefaService (TarefaRepository tarefaRepository) {
		this.tarefaRepository = tarefaRepository;
	}
	
	public Tarefa salvarTarefa (Tarefa tarefa) {
		return tarefaRepository.save(tarefa);
	}
	
	public boolean apagarTarefa (Long id) {
		Optional <Tarefa> tarefaOptional = tarefaRepository.findById(id);
		if(tarefaOptional.isPresent()) {
			tarefaRepository.deleteById(id);
			return true;
		}
		else {
			return false;
		}
	}
	
	public Tarefa atualizarTarefa(Long id, Tarefa tarefa) {
		Optional <Tarefa> tarefaOptional = tarefaRepository.findById(id);
		if(tarefaOptional.isPresent()) {
		return tarefaRepository.save(tarefa);
		}
		else {
			return null;
		}
	}
	
	public List <Tarefa> buscarTodasTarefas() {
		return tarefaRepository.findAll();
	}
	
	public Tarefa buscarTarefaPorId(Long id) {
		Optional <Tarefa> tarefaOptional = tarefaRepository.findById(id);
		return tarefaOptional.orElse(null);
	}
	
}
