package com.example.Task_Manager.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import com.example.Task_Manager.model.Task;
import com.example.Task_Manager.repository.TaskRepository;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    @Autowired
    private TaskRepository repo;

    @PostMapping
    public Task addTask(@RequestBody Task task) {
        return repo.save(task);
    }

    @GetMapping
    public List<Task> getAllTasks() {
        return repo.findAll();
    }
}