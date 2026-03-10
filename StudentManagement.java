package javaproject;


    

import java.util.ArrayList;

public class StudentManagement {

    ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student s) {
        students.add(s);
        System.out.println("Student added successfully!");
    }

    public void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }

        for (Student s : students) {
            s.displayStudent();
        }
    }

    public void searchStudent(int id) {
        for (Student s : students) {
            if (s.id == id) {
                s.displayStudent();
                return;
            }
        }
        System.out.println("Student not found.");
    }

    public void updateStudent(int id, String name, String dept, int marks) {
        for (Student s : students) {
            if (s.id == id) {
                s.name = name;
                s.department = dept;
                s.marks = marks;
                System.out.println("Student updated successfully.");
                return;
            }
        }
        System.out.println("Student not found.");
    }

    public void deleteStudent(int id) {
        for (Student s : students) {
            if (s.id == id) {
                students.remove(s);
                System.out.println("Student deleted successfully.");
                return;
            }
        }
        System.out.println("Student not found.");
    }
}