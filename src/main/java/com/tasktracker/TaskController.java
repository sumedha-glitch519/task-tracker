

package com.tasktracker;
//Controller is a class that returns a response to a path requested by user
//rest means that whatever the method returns, it will be returned to the client as response
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
public class TaskController {
  @GetMapping("/hello")
  public String HelloController() {
      return "Hello!";
  }
  
}
