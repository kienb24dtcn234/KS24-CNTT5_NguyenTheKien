package re.exam.controller;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import re.exam.model.entity.TaskItem;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Controller
public class TaskController {

    private final List<TaskItem> tasks = new ArrayList<>();

    public TaskController() {
        tasks.add(new TaskItem("T001", "Hoàn thành báo cáo tuần",
                LocalDate.now().plusDays(2), "HIGH"));
        tasks.add(new TaskItem("T002", "Ôn tập Java Web",
                LocalDate.now().plusDays(5), "MEDIUM"));
        tasks.add(new TaskItem("T003", "Dọn dẹp thư mục project",
                LocalDate.now().plusDays(1), "LOW"));
    }

    @GetMapping("/tasks")
    public String showTaskList(Model model) {
        model.addAttribute("tasks", tasks);
        return "task-list";
    }

    @GetMapping("/tasks/new")
    public String showCreateForm(Model model) {
        TaskItem taskItem = new TaskItem();
        taskItem.setPriority("MEDIUM");
        model.addAttribute("taskItem", taskItem);
        return "task-form";
    }

    @PostMapping("/tasks")
    public String handleCreateTask(
            @Valid @ModelAttribute("taskItem") TaskItem taskItem,
            BindingResult bindingResult,
            Model model) {

        if (bindingResult.hasErrors()) {
            return "task-form";
        }

        tasks.add(taskItem);
        return "redirect:/tasks";
    }
}

