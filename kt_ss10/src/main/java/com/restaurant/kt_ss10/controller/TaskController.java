package com.restaurant.kt_ss10.controller;
import com.restaurant.kt_ss10.model.TaskItem;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Controller
public class TaskController {

    private List<TaskItem> tasks = new ArrayList<>();

    public TaskController() {
        tasks.add(new TaskItem("1", "Làm bài Java", LocalDate.now().plusDays(1), "HIGH"));
        tasks.add(new TaskItem("2", "Đi học", LocalDate.now().plusDays(2), "MEDIUM"));
    }

    @GetMapping("/tasks")
    public String listTasks(Model model) {
        model.addAttribute("tasks", tasks);
        return "task-list";
    }

    @GetMapping("/tasks/new")
    public String showForm(Model model) {
        model.addAttribute("taskItem", new TaskItem());
        return "task-form";
    }


}