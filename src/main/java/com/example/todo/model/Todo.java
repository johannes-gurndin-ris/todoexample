package com.example.todo.model;

public class Todo {

    private final Long id;
    private final String title;
    private boolean done;

    public Todo(Long id, String title) {
        this.id = id;
        this.title = title;
        this.done = false;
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

    public void setDone(boolean done) {
        this.done = done;
    }
}
