package com.example.todo.service;

import com.example.todo.model.Todo;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class TodoService {

    private final Map<Long, Todo> store = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong();

    public Todo create(String title) {
        Long id = sequence.incrementAndGet();
        Todo todo = new Todo(id, title);
        store.put(id, todo);
        return todo;
    }

    public List<Todo> findAll() {
        return new ArrayList<>(store.values());
    }
}
