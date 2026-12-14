

package com.tasktracker;
//Controller is a class that returns a response to a path requested by user
//rest means that whatever the method returns, it will be returned to the client as response
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List;
@RestController

public class TaskController {
  private final TaskService t;
  public TaskController(TaskService t){
    this.t=t;
  }
  @GetMapping("/tasks")
  //when user requests for the path /tasks, the following function is called
  //it will call the function showTasks() i.e to display a list and return it to user

  public List<Task> showTasks(){
    return t.showTasks();
  }
  
}
