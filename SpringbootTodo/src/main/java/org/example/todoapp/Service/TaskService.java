package org.example.todoapp.Service;

import org.example.todoapp.Model.TaskModel;
import org.example.todoapp.Repository.TaskRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository repository;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    public TaskModel addTask(TaskModel task){
        return repository.save(task);
    }

    public List<TaskModel> getAllTasks(){
        return repository.findAll();
    }

    public TaskModel updateTasks(String id , TaskModel task){
        TaskModel existingTask = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("No Task Found"));
        existingTask.setTasks(task.getTasks());
        return repository.save(existingTask);
    }

    public void deleteTask(String id){
        TaskModel existingTask = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("No Task Found"));
        repository.delete(existingTask);
    }
}