package com.example.tasks;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class TaskService {
    private final TaskRepository repository;

    public TaskService(TaskRepository repository) { this.repository = repository; }

    public List<Task> findAll() { return repository.findAll(); }

    public Task create(String title) { return repository.save(new Task(title.trim())); }

    public Task rename(Long id, String title) {
        Task task = find(id);
        task.setTitle(title.trim());
        return task;
    }

    public Task setCompleted(Long id, boolean completed) {
        Task task = find(id);
        task.setCompleted(completed);
        return task;
    }

    public void delete(Long id) { repository.delete(find(id)); }

    private Task find(Long id) {
        return repository.findById(id).orElseThrow(() -> new TaskNotFoundException(id));
    }
}
