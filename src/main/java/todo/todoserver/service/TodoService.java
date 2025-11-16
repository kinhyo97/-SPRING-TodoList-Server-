package todo.todoserver.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import todo.todoserver.domain.Todo;
import todo.todoserver.repository.TodoRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TodoService {

    private final TodoRepository todoRepository;

    public Todo add(Long userId, String title) {
        Todo todo = Todo.builder()
                .userId(userId)
                .title(title)
                .completed(false)
                .build();

        return todoRepository.save(todo);
    }

    public List<Todo> list(Long userId) {
        return todoRepository.findByUserId(userId);
    }

    public Todo update(Long id, boolean completed, String title) {
        Todo todo = todoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Todo 없음"));

        todo.setCompleted(completed);
        todo.setTitle(title);

        return todoRepository.save(todo);
    }

    public void delete(Long id) {
        todoRepository.deleteById(id);
    }
}
