package com.example.tarefa_api.Controller;

import com.example.tarefa_api.Model.Tarefa;
import com.example.tarefa_api.Repository.TarefaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/tarefas")
public class TarefaController {

    @Autowired 
    private TarefaRepository tarefaRepository;

    //INSERIR
    @PostMapping
    public ResponseEntity<Tarefa> create(@RequestBody Tarefa tarefa) {
        Tarefa novaTarefa = tarefaRepository.save(tarefa);
        return ResponseEntity.status(HttpStatus.CREATED).body(novaTarefa);
    }

    //LISTAR TODOS
    @GetMapping
    public ResponseEntity<List<Tarefa>> list() {
        return ResponseEntity.ok(tarefaRepository.findAll());
    }

    //ATUALIZAR
    @PutMapping("/{id}")
    public ResponseEntity<Tarefa> update(@PathVariable Long id, @RequestBody Tarefa tarefaDetalhes) {
        return tarefaRepository.findById(id)
            .map(tarefa -> {
                tarefa.setNome(tarefaDetalhes.getNome());
                tarefa.setResponsavel(tarefaDetalhes.getResponsavel());
                tarefa.setDataEntrega(tarefaDetalhes.getDataEntrega());
                Tarefa atualizada = tarefaRepository.save(tarefa);
                return ResponseEntity.ok(atualizada);
            }).orElse(ResponseEntity.notFound().build());
    }

    //EXCLUIR
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (tarefaRepository.existsById(id)) {
            tarefaRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}