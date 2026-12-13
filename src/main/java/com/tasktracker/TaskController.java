

package com.tasktracker;
//Controller is a class that returns a response to a path requested by user
//rest means that whatever the method returns, it will be returned to the client as response
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List;
@RestController
public class TaskController {
  @GetMapping("/tasks")
  public List<Task> showTasks(){
    return List.of(new Task(1,"Study Java","Doing"),new Task(2,"Solve Puzzle","Completed"));
  }
  
}
