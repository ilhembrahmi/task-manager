package com.taskmanager.taskmanager.service;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import com.taskmanager.taskmanager.model.Task;
import com.taskmanager.taskmanager.repository.TaskRepository;

class TaskServiceTest {

    @Test
    void testAddTask() {
        TaskRepository repo = mock(TaskRepository.class);
        TaskService service = new TaskService(repo);

        Task task = new Task();
        task.setTitle("Test");

        when(repo.save(task)).thenReturn(task);

        Task result = service.addTask(task);

        assertEquals("Test", result.getTitle());
        verify(repo, times(1)).save(task);
    }
}

