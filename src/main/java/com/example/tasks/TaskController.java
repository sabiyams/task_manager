package com.example.tasks;

import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {
    private final TaskService service;

    public TaskController(TaskService service) { this.service = service; }

    @GetMapping
    public List<Task> list() { return service.findAll(); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Task add(@Valid @RequestBody TaskRequest request) { return service.create(request.title()); }

    @PutMapping("/{id}")
    public Task edit(@PathVariable("id") Long id, @Valid @RequestBody TaskRequest request) {
        return service.rename(id, request.title());
    }

    @PatchMapping("/{id}/complete")
    public Task complete(@PathVariable("id") Long id, @RequestParam(name = "value", defaultValue = "true") boolean value) {
        return service.setCompleted(id, value);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable("id") Long id) { service.delete(id); }
}
