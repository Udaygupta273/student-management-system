package com.studentmanagement;
public class Student {
 private int id; private String name,email,course; private int age;
 public Student(int id,String name,String email,String course,int age){this.id=id;this.name=name;this.email=email;this.course=course;this.age=age;}
 public Student(String name,String email,String course,int age){this(0,name,email,course,age);}
 public int getId(){return id;} public String getName(){return name;} public String getEmail(){return email;} public String getCourse(){return course;} public int getAge(){return age;}
 public String toString(){return String.format("ID: %d | Name: %s | Email: %s | Course: %s | Age: %d",id,name,email,course,age);}
}
