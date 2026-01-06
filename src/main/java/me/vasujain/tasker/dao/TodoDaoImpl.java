package me.vasujain.tasker.dao;

import me.vasujain.tasker.model.Todo;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class TodoDaoImpl implements TodoDao {

    private final JdbcTemplate jdbcTemplate;
    private final TodoRowMapper rowMapper = new TodoRowMapper();

    public TodoDaoImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public Todo save(Todo todo) {

        String sql = """
            INSERT INTO todos (title, description, completed)
            VALUES (?, ?, ?)
            RETURNING id
        """;

        Long id = jdbcTemplate.queryForObject(
                sql,
                Long.class,
                todo.getTitle(),
                todo.getDescription(),
                todo.isCompleted()
        );

        todo.setId(id);
        return todo;
    }

    @Override
    public List<Todo> findAll() {
        return jdbcTemplate.query(
                "SELECT * FROM todos ORDER BY created_at DESC",
                rowMapper
        );
    }

    @Override
    public Optional<Todo> findById(Long id) {
        return jdbcTemplate.query(
                        "SELECT * FROM todos WHERE id = ?",
                        rowMapper,
                        id
                )
                .stream()
                .findFirst();
    }

    @Override
    public void update(Todo todo) {
        String sql = """
            UPDATE todos
            SET title = ?, description = ?, completed = ?
            WHERE id = ?
        """;

        jdbcTemplate.update(
                sql,
                todo.getTitle(),
                todo.getDescription(),
                todo.isCompleted(),
                todo.getId()
        );
    }

    @Override
    public void deleteById(Long id) {
        jdbcTemplate.update(
                "DELETE FROM todos WHERE id = ?",
                id
        );
    }
}
