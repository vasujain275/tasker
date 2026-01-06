package me.vasujain.tasker.service.impl;

import lombok.RequiredArgsConstructor;
import me.vasujain.tasker.dao.TodoDao;
import me.vasujain.tasker.model.Todo;
import me.vasujain.tasker.service.TodoService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TodoServiceImpl implements TodoService {

    private final TodoDao todoDao;

    @Override
    public Todo create(Todo todo) {
        todo.setCompleted(false); // default safety
        return todoDao.save(todo);
    }

    @Override
    public List<Todo> getAll() {
        return todoDao.findAll();
    }

    @Override
    public Todo getById(Long id) {
        return todoDao.findById(id)
                .orElseThrow(() -> new RuntimeException("Todo not found with id: " + id));
    }

    @Override
    public Todo update(Long id, Todo updatedTodo) {
        Todo existing = getById(id);

        existing.setTitle(updatedTodo.getTitle());
        existing.setDescription(updatedTodo.getDescription());
        existing.setCompleted(updatedTodo.isCompleted());

        todoDao.update(existing);
        return existing;
    }

    @Override
    public void delete(Long id) {
        getById(id); // ensure exists
        todoDao.deleteById(id);
    }
}
