package com.projetoGerenciamentoTarefas.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.projetoGerenciamentoTarefas.entities.ItemExecucao;
import com.projetoGerenciamentoTarefas.repository.ItemExecucaoRepository;

@Service

public class ItemExecucaoService {
	
private final ItemExecucaoRepository itemExecucaoRepository;
    
    public ItemExecucaoService(ItemExecucaoRepository itemExecucaoRepository) {
        this.itemExecucaoRepository = itemExecucaoRepository;
    }
    
    public ItemExecucao salvarItemExecucao(ItemExecucao itemExecucao) {
        return itemExecucaoRepository.save(itemExecucao);
    }
    
    public boolean apagarItemExecucao(Long id) {
        Optional<ItemExecucao> itemExecucaoOptional = itemExecucaoRepository.findById(id);
        if(itemExecucaoOptional.isPresent()) {
            itemExecucaoRepository.deleteById(id);
            return true;
        } else {
            return false;
        }
    }
    
    public ItemExecucao atualizarItemExecucao(Long id, ItemExecucao itemExecucao) {
        Optional<ItemExecucao> itemExecucaoOptional = itemExecucaoRepository.findById(id);
        if(itemExecucaoOptional.isPresent()) {
            return itemExecucaoRepository.save(itemExecucao);
        } else {
            return null;
        }
    }
    
    public List<ItemExecucao> buscarTodosItensExecucao() {
        return itemExecucaoRepository.findAll();
    }
    
    public ItemExecucao buscarItemExecucaoPorId(Long id) {
        Optional<ItemExecucao> itemExecucaoOptional = itemExecucaoRepository.findById(id);
        return itemExecucaoOptional.orElse(null);
    }

}
