package com.niharika.taskapi.repository;

import com.niharika.taskapi.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    // JpaRepository provides basic CRUD methods automatically:
    // - findAll()
    // - findById()
    // - save()
    // - deleteById()
    // No need to implement them!
}