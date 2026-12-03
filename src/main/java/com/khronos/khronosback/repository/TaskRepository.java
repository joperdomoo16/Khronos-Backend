package com.khronos.khronosback.repository;

import com.khronos.khronosback.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {
}
