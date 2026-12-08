
package edu.iesrafaelalberti.minispringboottask.service;

import edu.iesrafaelalberti.minispringboottask.CreateTaskDTO;
import edu.iesrafaelalberti.minispringboottask.SimpleTask;
import edu.iesrafaelalberti.minispringboottask.Task;
import edu.iesrafaelalberti.minispringboottask.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TaskService {

    private final TaskRepository repository;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    public SimpleTask createTask(CreateTaskDTO dto) {
        Task task = repository.save(new Task(dto.title().strip()));
        return toSimpleTask(task);
    }

    public List<SimpleTask> findAll() {
        return repository.findAll().stream()
                .map(TaskService::toSimpleTask)
                .toList();
    }

    public Optional<SimpleTask> findById(Long id) {
        return repository.findById(id).map(TaskService::toSimpleTask);
    }

    private static SimpleTask toSimpleTask(Task task) {
        return new SimpleTask(task.getId(), task.getTitle(), task.isCompleted());
    }
}
