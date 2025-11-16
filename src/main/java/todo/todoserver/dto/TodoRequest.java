package todo.todoserver.dto;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class TodoRequest {
    private String title;
    private boolean completed;
}
