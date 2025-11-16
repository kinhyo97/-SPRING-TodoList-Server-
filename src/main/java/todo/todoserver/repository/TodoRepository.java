package todo.todoserver.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import todo.todoserver.domain.Todo;
import todo.todoserver.domain.User;

import java.util.List;

public interface TodoRepository extends JpaRepository<Todo, Long> {
    List<Todo> findByUserId(Long userId);
}
