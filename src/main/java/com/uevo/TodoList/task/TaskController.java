package com.uevo.TodoList.task;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.uevo.TodoList.utils.Utils;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    @Autowired
    private ITaskRepository taskRepository;
    
    @PostMapping("/")
    public ResponseEntity createTask(@RequestBody TaskModel task, HttpServletRequest request){
        System.out.println("Chegou aqui no controller" + request.getAttribute("idUser"));
        var idUser = request.getAttribute("idUser");
        task.setUserId((UUID) idUser);

        var currentDate = LocalDateTime.now();

        if(currentDate.isAfter(task.getStartAt()) || currentDate.isAfter(task.getEndAt())){
            return ResponseEntity.status(400).body("A data de início não deve ser menor que a data atual");
        }

        if(task.getStartAt().isAfter(task.getEndAt())){
            return ResponseEntity.status(400).body("A data de início deve ser menor que a data de término");
        }

        var taskCreated = this.taskRepository.save(task);
        return ResponseEntity.status(201).body(taskCreated);
    }

    @GetMapping("/")
    public List<TaskModel> getTask(HttpServletRequest request){
        var idUser = request.getAttribute("idUser");
        var tasks = this.taskRepository.findByUserId((UUID) idUser);
        return tasks;
    }

    @PutMapping("/{id}")
    public ResponseEntity update(@RequestBody TaskModel task, HttpServletRequest request, @PathVariable UUID id){

        var idUser = request.getAttribute("idUser");
        task.setUserId((UUID) idUser);

        var existingTask = this.taskRepository.findById(id).orElse(null);

        if(existingTask == null){
            return ResponseEntity.status(404).body("Tarefa não encontrada");
        }

        if(!existingTask.getUserId().equals(idUser)){
            return ResponseEntity.status(403).body("Você não tem permissão para atualizar essa tarefa");
        }

        Utils.copyNonNullProperties(task, existingTask);

        task.setId(id);
        task.setCreatedAt(LocalDateTime.now());

        var taskUpdated = this.taskRepository.save(existingTask);
        return ResponseEntity.ok().body(taskUpdated);
    }
    
}
