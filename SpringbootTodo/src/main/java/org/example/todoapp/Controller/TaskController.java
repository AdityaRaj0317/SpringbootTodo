package org.example.todoapp.Controller;


import org.example.todoapp.Model.TaskModel;
import org.example.todoapp.Service.TaskService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
public class TaskController {

    private final TaskService service;

    public TaskController(TaskService service) {
        this.service = service;
    }

    @PostMapping("/add-task")
    public TaskModel addTask(@RequestBody TaskModel task){
        return service.addTask(task);
    }


    @GetMapping("/tasks")
    public List<TaskModel> getTasks(){
        return service.getAllTasks();
    }

    @PutMapping("/update/{id}")
    public TaskModel updateTask(@PathVariable String id, @RequestBody TaskModel task){
        return service.updateTasks(id,task);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteTask(@PathVariable String id){
        service.deleteTask(id);
    }
}
