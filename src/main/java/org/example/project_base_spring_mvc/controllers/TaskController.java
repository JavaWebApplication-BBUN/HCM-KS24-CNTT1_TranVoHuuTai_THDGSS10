package org.example.project_base_spring_mvc.controllers;

import jakarta.validation.Valid;
import org.example.project_base_spring_mvc.models.TaskItem;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Controller
@RequestMapping("/tasks")
public class TaskController {

    private static final List<TaskItem> taskList = new ArrayList<>();

    static {
        taskList.add(new TaskItem(
                UUID.randomUUID().toString(),
                "Thiết kế giao diện trang chủ",
                LocalDate.now().plusDays(10),
                "HIGH"
        ));
        taskList.add(new TaskItem(
                UUID.randomUUID().toString(),
                "Viết báo cáo thực tập",
                LocalDate.now().plusDays(20),
                "MEDIUM"
        ));
        taskList.add(new TaskItem(
                UUID.randomUUID().toString(),
                "Kiểm thử chức năng đăng nhập",
                LocalDate.now().plusDays(5),
                "HIGH"
        ));
        taskList.add(new TaskItem(
                UUID.randomUUID().toString(),
                "Cập nhật tài liệu API",
                LocalDate.now().plusDays(15),
                "LOW"
        ));
        taskList.add(new TaskItem(
                UUID.randomUUID().toString(),
                "Tối ưu hóa truy vấn cơ sở dữ liệu",
                LocalDate.now().plusDays(7),
                "MEDIUM"
        ));
    }

    @GetMapping
    public String listTasks(Model model) {
        model.addAttribute("tasks", taskList);
        return "task-list";
    }

    @GetMapping("/new")
    public String showForm(Model model) {
        model.addAttribute("taskItem", new TaskItem());
        return "task-form";
    }

    @PostMapping("/save")
    public String saveTask(@Valid @ModelAttribute("taskItem") TaskItem taskItem,
                           BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "task-form";
        }
        if (taskItem.getId() == null || taskItem.getId().isBlank()) {
            taskItem.setId(UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        }
        taskList.add(taskItem);
        return "redirect:/tasks";
    }
}
