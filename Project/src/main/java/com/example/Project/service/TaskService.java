package com.example.Project.service;

import com.example.Project.domain.Task;

import java.util.List;

public interface TaskService {

    Task createTask(Task task);

    Task getTaskById(String id);

    List<Task> getAllTasks();

    Task updateTask(String id, Task task);

    void deleteTask(String id);

    Task markCompleted(String id);

    Task archiveTask(String id);
}
