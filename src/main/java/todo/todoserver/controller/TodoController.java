package todo.todoserver.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import todo.todoserver.domain.User;
import todo.todoserver.dto.TodoRequest;
import todo.todoserver.service.TodoService;

import jakarta.servlet.http.HttpSession;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/todo")
@CrossOrigin(origins = "http://localhost:5173", allowCredentials = "true")
public class TodoController {

    private final TodoService todoService;

    @PostMapping("/add")
    public ResponseEntity<?> add(@RequestBody TodoRequest req, HttpSession session) {
        User user = (User) session.getAttribute("loginUser");
        if (user == null) return ResponseEntity.status(401).body("로그인 필요");

        return ResponseEntity.ok(todoService.add(user.getId(), req.getTitle()));
    }

    @GetMapping("/list")
    public ResponseEntity<?> list(HttpSession session) {
        User user = (User) session.getAttribute("loginUser");
        if (user == null) return ResponseEntity.status(401).body("로그인 필요");

        return ResponseEntity.ok(todoService.list(user.getId()));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody TodoRequest req) {
        return ResponseEntity.ok(todoService.update(id, req.isCompleted(), req.getTitle()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        todoService.delete(id);
        return ResponseEntity.ok("삭제 완료");
    }
}
