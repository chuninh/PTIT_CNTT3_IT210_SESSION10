package com.restaurant.kt_ss10.model;

import jakarta.validation.constraints.*;

import java.time.LocalDate;

public class TaskItem {

    private String id;

    @NotBlank(message = "Title không được để trống")
    @Size(min = 5, message = "Title phải >= 5 ký tự")
    private String title;

    @NotNull(message = "Deadline không được để trống")
    @Future(message = "Deadline phải là ngày tương lai")
    private LocalDate deadline;

    @Pattern(regexp = "HIGH|MEDIUM|LOW", message = "Priority phải là HIGH, MEDIUM hoặc LOW")
    private String priority;

    public TaskItem(){

    }
    public TaskItem(String id,String title,LocalDate deadline,String priority){
        this.title=title;
        this.priority=priority;
        this.deadline=deadline;
        this.id=id;

    }
    public void setId(String id) {
        this.id = id;
    }

    public void setDeadline(LocalDate deadline) {
        this.deadline = deadline;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getId() {
        return id;
    }

    public LocalDate getDeadline() {
        return deadline;
    }

    public String getPriority() {
        return priority;
    }

    public String getTitle() {
        return title;
    }

}