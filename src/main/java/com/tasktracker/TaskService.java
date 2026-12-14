package com.tasktracker;
import java.util.List;
//Separating task services from task controllers
//earlier task controller had to handle accept request, perform function, provide response
//now we separate the request and respond from the function performing part
//using task services

import org.springframework.stereotype.Service;
//a SERVICE is a class that performs some functions and returns some data
//@Service allows for creation of class without us doing it

@Service
public class TaskService {
  //this method basically returns a list containing details of one task
  public List<Task> showTasks(){
    return List.of(new Task(1,"Study Java","Completed"));

  }
  
}
