package me.vasujain.tasker.dao;

import me.vasujain.tasker.model.Todo;

import java.util.List;
import java.util.Optional;

public interface TodoDao {
    Todo save(Todo todo);
    List<Todo> findAll();
    Optional<Todo> findById(Long id);
    void update(Todo todo);
    void deleteById(Long id);
}
