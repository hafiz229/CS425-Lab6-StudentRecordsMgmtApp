package edu.mum.cs.cs425.demos.studentrecordsmgmtapp.repository;

import edu.mum.cs.cs425.demos.studentrecordsmgmtapp.model.Student;

import java.time.LocalDate;

public class StudentRepository {

    public Student[] getStudents() {

        return new Student[]{
                new Student(110001, "Dave", LocalDate.of(1951, 11, 18)),
                new Student(110002, "Anna", LocalDate.of(1990, 12, 7)),
                new Student(110003, "Erica", LocalDate.of(1974, 1, 31)),
                new Student(110004, "Carlos", LocalDate.of(2009, 8, 22)),
                new Student(110005, "Bob", LocalDate.of(1990, 3, 5))
        };
    }
}