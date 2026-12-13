package com.tasktracker;
//this is a file that represents the information needed to represent a single task
//each task is to contain three items: id, task name and status of task
//using a constructor, we can initialise the values of these items ig
public class Task {
  private int id;
  private String task;
  private String status;
  //private cuz we want to provide encapsulation
  //provide access only through getters
  Task(int id, String task, String status){
    this.id=id;
    this.task=task;
    this.status=status;
  }
  //getters
  public int getId(){
    return id;
  }
  public String getTask(){
    return task;
  }
  public String getStatus(){
    return status;
  }
}
