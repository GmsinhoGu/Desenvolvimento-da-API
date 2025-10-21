package com.example.tarefa_api.Repository;

import com.example.tarefa_api.Model.Tarefa;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TarefaRepository extends JpaRepository<Tarefa, Long> {

}
