package com.klu;

import org.springframework.stereotype.Component;

@Component
public class Student {
  public void display() {
    System.out.println("Studnet Bean got created");
  }
}