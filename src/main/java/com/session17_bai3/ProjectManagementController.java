package com.session17_bai3;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.UUID;

@RestController
@RequestMapping("/api")
public class ProjectManagementController {

    private final TaskService taskService;

    public ProjectManagementController(TaskService taskService) {
        this.taskService = taskService;
    }

    // Chi PO moi duoc tao du an
    @PreAuthorize("hasRole('PO')")
    @PostMapping("/projects")
    public String createProject() {
        return "Du an moi da duoc tao boi Product Owner.";
    }

    // Chi SM moi duoc quan ly sprint
    @PreAuthorize("hasRole('SM')")
    @PutMapping("/sprints/{id}")
    public String manageSprint(@PathVariable UUID id) {
        return "Sprint " + id + " da duoc quan ly boi Scrum Master.";
    }

    // Chi DEV hoac QA moi duoc cap nhat trang thai task cua chinh ho
    // isTaskOwner kiem tra xem nguoi dang dang nhap co phai chu so huu task do khong
    @PreAuthorize("(hasRole('DEV') or hasRole('QA')) and @taskService.isTaskOwner(#taskId, principal.username)")
    @PutMapping("/tasks/{taskId}/status")
    public String updateTaskStatus(@PathVariable UUID taskId) {
        return "Trang thai tac vu " + taskId + " da duoc cap nhat.";
    }

    // Chi nguoi tao task hoac PO moi duoc xoa task
    // getTaskCreator tra ve username nguoi tao, so sanh voi principal.username
    @PreAuthorize("hasRole('PO') or @taskService.getTaskCreator(#taskId).equals(principal.username)")
    @DeleteMapping("/tasks/{taskId}")
    public String deleteTask(@PathVariable UUID taskId) {
        return "Tac vu " + taskId + " da duoc xoa.";
    }
}
