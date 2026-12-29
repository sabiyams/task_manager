package com.example.tasks;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Optional;
import org.junit.jupiter.api.Test;

class TaskServiceTest {
    private final TaskRepository repository = mock(TaskRepository.class);
    private final TaskService service = new TaskService(repository);

    @Test
    void marksTaskAsCompleted() {
        when(repository.findById(1L)).thenReturn(Optional.of(new Task("Study")));
        assertTrue(service.setCompleted(1L, true).isCompleted());
    }

    @Test
    void throwsWhenTaskIsMissing() {
        when(repository.findById(9L)).thenReturn(Optional.empty());
        assertThrows(TaskNotFoundException.class, () -> service.delete(9L));
    }
}
