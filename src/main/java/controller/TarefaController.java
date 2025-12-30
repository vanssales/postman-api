package com.exemplo.tarefas.controller;

import com.exemplo.tarefas.model.Tarefa;
import com.exemplo.tarefas.repository.TarefaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tarefas")
public class TarefaController {

    @Autowired
    private TarefaRepository repository;

    // TESTE 1 - INSERIR UMA OU VÁRIAS TAREFAS
    @PostMapping
    public ResponseEntity<List<Tarefa>> criar(@RequestBody List<Tarefa> tarefas) {
        List<Tarefa> salvas = repository.saveAll(tarefas);
        return ResponseEntity.ok(salvas);
    }

    // TESTE 2 - LISTAR
    @GetMapping
    public List<Tarefa> listar() {
        return repository.findAll();
    }

    // TESTE 3 - ATUALIZAR
    @PutMapping("/{id}")
    public Tarefa atualizar(@PathVariable Long id, @RequestBody Tarefa novaTarefa) {
        return repository.findById(id).map(tarefa -> {
            tarefa.setNome(novaTarefa.getNome());
            tarefa.setResponsavel(novaTarefa.getResponsavel());
            tarefa.setDataEntrega(novaTarefa.getDataEntrega());
            return repository.save(tarefa);
        }).orElseThrow(() -> new RuntimeException("Tarefa não encontrada com id: " + id));
    }

    // TESTE 4 - REMOVER
    @DeleteMapping("/{id}")
    public void remover(@PathVariable Long id) {
        repository.deleteById(id);
    }
}
