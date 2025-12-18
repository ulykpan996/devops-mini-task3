package kz.iitu.demo;

import kz.iitu.demo.dto.TaskRequest;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class TaskController {

    private final List<String> tasks = new ArrayList<>();

    @GetMapping("/tasks")
    public List<String> getTasks() {
        return tasks;
    }

    @PostMapping("/tasks")
    public String createTask(@Valid @RequestBody TaskRequest request) {
        tasks.add(request.getTitle());
        return "Task created";
    }

    @PutMapping("/tasks/{index}")
    public String updateTask(@PathVariable int index,
                             @Valid @RequestBody TaskRequest request) {
        tasks.set(index, request.getTitle());
        return "Task updated";
    }

    @DeleteMapping("/tasks/{index}")
    public String deleteTask(@PathVariable int index) {
        tasks.remove(index);
        return "Task deleted";
    }
}
