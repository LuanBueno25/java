package com.projetoGerenciamentoTarefas.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.projetoGerenciamentoTarefas.entities.ItemExecucao;

@RestController
@RequestMapping("/itemExecucao")

public class ItemExecucaoService {

private final ItemExecucaoService itemExecucaoService;
    
    public ItemExecucaoController(ItemExecucaoService itemExecucaoService) {
        this.itemExecucaoService = itemExecucaoService;
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<ItemExecucao> buscarItemExecucaoPorId(@PathVariable Long id) {
        ItemExecucao itemExecucao = itemExecucaoService.buscarItemExecucaoPorId(id);
        if (itemExecucao != null) {
            return ResponseEntity.ok(itemExecucao);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    @GetMapping("/")
    public ResponseEntity<List<ItemExecucao>> buscarTodosItensExecucao() {
        List<ItemExecucao> itensExecucao = itemExecucaoService.buscarTodosItensExecucao();
        return ResponseEntity.ok(itensExecucao);
    }
    
    @PostMapping("/")
    public ResponseEntity<ItemExecucao> salvarItemExecucao(@RequestBody ItemExecucao itemExecucao) {
        ItemExecucao salvarItemExecucao = itemExecucaoService.salvarItemExecucao(itemExecucao);
        return ResponseEntity.status(HttpStatus.CREATED).body(salvarItemExecucao);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<ItemExecucao> alterarItemExecucao(@PathVariable Long id, @RequestBody ItemExecucao itemExecucao) {
        ItemExecucao atualizarItemExecucao = itemExecucaoService.atualizarItemExecucao(id, itemExecucao);
        if (atualizarItemExecucao != null) {
            return ResponseEntity.ok(atualizarItemExecucao);
        } else {
            return ResponseEntity.noContent().build();
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> apagarItemExecucao(@PathVariable Long id) {
        boolean apagado = itemExecucaoService.apagarItemExecucao(id);
        if (apagado) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
	
}
