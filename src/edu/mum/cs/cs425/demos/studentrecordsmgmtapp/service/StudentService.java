package edu.mum.cs.cs425.demos.studentrecordsmgmtapp.service;

import edu.mum.cs.cs425.demos.studentrecordsmgmtapp.model.Student;
import edu.mum.cs.cs425.demos.studentrecordsmgmtapp.repository.StudentRepository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class StudentService {

    private final StudentRepository studentRepository = new StudentRepository();

    public Student[] getAllStudentsSortedByName() {
        Student[] students = studentRepository.getStudents();
        Arrays.sort(students, Comparator.comparing(Student::getName));
        return students;
    }

    public Student getNewestStudent() {
        return Arrays.stream(studentRepository.getStudents())
                .max(Comparator.comparing(Student::getDateOfAdmission))
                .orElse(null);
    }

    public Student getOldestStudent() {
        return Arrays.stream(studentRepository.getStudents())
                .min(Comparator.comparing(Student::getDateOfAdmission))
                .orElse(null);
    }

    public int getTotalStudents() {
        return studentRepository.getStudents().length;
    }

    public List<Student> getListOfPlatinumAlumniStudents() {

        List<Student> platinumStudents = new ArrayList<>();

        LocalDate today = LocalDate.now();

        for (Student student : studentRepository.getStudents()) {

            if (student.getDateOfAdmission().plusYears(30).isBefore(today)
                    || student.getDateOfAdmission().plusYears(30).isEqual(today)) {

                platinumStudents.add(student);
            }
        }

        platinumStudents.sort(
                Comparator.comparing(Student::getDateOfAdmission).reversed()
        );

        return platinumStudents;
    }
}