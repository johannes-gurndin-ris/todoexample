package com.example.todo.dto;

import com.example.todo.model.Todo;

public class TodoResponse {

    private final Long id;
    private final String title;
    private final boolean done;

    public TodoResponse(Long id, String title, boolean done) {
        this.id = id;
        this.title = title;
        this.done = done;
    }

    public static TodoResponse from(Todo todo) {
        return new TodoResponse(todo.getId(), todo.getTitle(), todo.isDone());
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public boolean isDone() {
        return done;
    }
}
