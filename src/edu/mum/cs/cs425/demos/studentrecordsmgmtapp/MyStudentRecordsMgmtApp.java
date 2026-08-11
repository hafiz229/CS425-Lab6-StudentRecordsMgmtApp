package edu.mum.cs.cs425.demos.studentrecordsmgmtapp;

import edu.mum.cs.cs425.demos.studentrecordsmgmtapp.model.Student;
import edu.mum.cs.cs425.demos.studentrecordsmgmtapp.service.StudentService;

public class MyStudentRecordsMgmtApp {

    public static void main(String[] args) {

        StudentService studentService = new StudentService();

        System.out.println("==============================================");
        System.out.println("     STUDENT RECORDS MANAGEMENT SYSTEM");
        System.out.println("==============================================");

        System.out.println("\nTotal Students : "
                + studentService.getTotalStudents());

        System.out.println("\n========== LIST OF ALL STUDENTS ==========");

        Student[] students = studentService.getAllStudentsSortedByName();

        for (Student student : students) {
            System.out.println(student);
        }

        System.out.println("\nOldest Student");
        System.out.println(studentService.getOldestStudent());

        System.out.println("\nNewest Student");
        System.out.println(studentService.getNewestStudent());

        System.out.println("\n========== PLATINUM ALUMNI STUDENTS ==========");

        for (Student student : studentService.getListOfPlatinumAlumniStudents()) {
            System.out.println(student);
        }
    }
}