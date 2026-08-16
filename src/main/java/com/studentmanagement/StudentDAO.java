package com.studentmanagement;
import java.sql.*; import java.util.*;
public class StudentDAO {
 public void addStudent(Student s)throws SQLException{
  String q="INSERT INTO students(name,email,course,age) VALUES(?,?,?,?)";
  try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement(q)){p.setString(1,s.getName());p.setString(2,s.getEmail());p.setString(3,s.getCourse());p.setInt(4,s.getAge());p.executeUpdate();}
 }
 public void updateStudent(int id,Student s)throws SQLException{
  String q="UPDATE students SET name=?,email=?,course=?,age=? WHERE id=?";
  try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement(q)){p.setString(1,s.getName());p.setString(2,s.getEmail());p.setString(3,s.getCourse());p.setInt(4,s.getAge());p.setInt(5,id);p.executeUpdate();}
 }
 public void deleteStudent(int id)throws SQLException{
  try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement("DELETE FROM students WHERE id=?")){p.setInt(1,id);p.executeUpdate();}
 }
 public List<Student> getAllStudents()throws SQLException{return query("SELECT * FROM students ORDER BY id",null);}
 public List<Student> searchStudents(String k)throws SQLException{return query("SELECT * FROM students WHERE name LIKE ? OR email LIKE ? OR course LIKE ?",k);}
 private List<Student> query(String q,String k)throws SQLException{
  List<Student> list=new ArrayList<>();
  try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement(q)){
   if(k!=null){String x="%"+k+"%";p.setString(1,x);p.setString(2,x);p.setString(3,x);}
   try(ResultSet r=p.executeQuery()){while(r.next())list.add(new Student(r.getInt("id"),r.getString("name"),r.getString("email"),r.getString("course"),r.getInt("age")));}
  } return list;
 }
}
