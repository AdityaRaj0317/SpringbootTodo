package org.example.todoapp.Repository;

import org.example.todoapp.Model.TaskModel;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface TaskRepository extends MongoRepository<TaskModel, String> {
}
