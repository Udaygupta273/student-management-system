package com.studentmanagement;
import java.sql.SQLException; import java.util.*;
public class Main {
 static Scanner sc=new Scanner(System.in); static StudentDAO dao=new StudentDAO();
 public static void main(String[] args){
  System.out.println("=== Student Management System ===");
  while(true){System.out.println("\n1. Add Student\n2. View All Students\n3. Search Student\n4. Update Student\n5. Delete Student\n6. Exit");System.out.print("Choose: ");
   try{switch(sc.nextLine()){case"1"->add();case"2"->show(dao.getAllStudents());case"3"->search();case"4"->update();case"5"->delete();case"6"-> {return;}default->System.out.println("Invalid option.");}}catch(Exception e){System.out.println("Error: "+e.getMessage());}
  }
 }
 static void add()throws SQLException{System.out.print("Name: ");String n=sc.nextLine();System.out.print("Email: ");String e=sc.nextLine();System.out.print("Course: ");String c=sc.nextLine();System.out.print("Age: ");int a=Integer.parseInt(sc.nextLine());dao.addStudent(new Student(n,e,c,a));System.out.println("Student added.");}
 static void search()throws SQLException{System.out.print("Search: ");show(dao.searchStudents(sc.nextLine()));}
 static void update()throws SQLException{System.out.print("ID: ");int id=Integer.parseInt(sc.nextLine());System.out.print("Name: ");String n=sc.nextLine();System.out.print("Email: ");String e=sc.nextLine();System.out.print("Course: ");String c=sc.nextLine();System.out.print("Age: ");int a=Integer.parseInt(sc.nextLine());dao.updateStudent(id,new Student(n,e,c,a));System.out.println("Student updated.");}
 static void delete()throws SQLException{System.out.print("ID: ");dao.deleteStudent(Integer.parseInt(sc.nextLine()));System.out.println("Student deleted.");}
 static void show(List<Student> s){if(s.isEmpty())System.out.println("No students found.");else s.forEach(System.out::println);}
}
