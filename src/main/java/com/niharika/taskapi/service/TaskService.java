package com.niharika.taskapi.service;

import com.niharika.taskapi.model.Task;
import com.niharika.taskapi.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TaskService {

    @Autowired
    private TaskRepository taskRepository;

    // get all taks
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    // get task by id
    public Optional<Task> getTaskById(Long id) {
        return taskRepository.findById(id);
    }

    // create new task
    public Task createTask(Task task) {
        return taskRepository.save(task);
    }

    // update task
    public Task updateTask(Long id, Task taskDetails) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found with id: " + id));

        task.setTitle(taskDetails.getTitle());
        task.setDescription(taskDetails.getDescription());
        task.setCompleted(taskDetails.getCompleted());

        return taskRepository.save(task);
    }

    // delete task
    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }
}
