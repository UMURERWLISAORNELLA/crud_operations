package org.example.servicecontrollerr.Services;

import org.example.servicecontrollerr.Models.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {
//    private Map<Integer, Student> students = new HashMap<>();

    private List< Student> students = new ArrayList<>();

    public StudentService()
    {
        students.add( new Student(1, "lisa", 20));
        students.add(new Student(2, "Nicole", 19));
        students.add( new Student(3, "Sandra", 22));
        students.add( new Student(4, "Passy", 25));
        students.add( new Student(5, "Daella", 27));
    }


    public List<Student> getAllStudents(){
        return students;
    }
    public Student getStudentById(int id){
        return students.stream().filter(student -> student.getId() == id).findFirst().orElse(null);
    }
    public void addStudent(Student student){
        students.add(student);
    }

//    public void updateStudent(Student student) {
//        students.set(students.indexOf(student), student);
//    }

    public void updateStudentById(Student student) {
        students.set(students.indexOf(student), student);
    }

    public void deleteStudent(int id) {
        students.removeIf(student -> student.getId() == id);
    }
}
