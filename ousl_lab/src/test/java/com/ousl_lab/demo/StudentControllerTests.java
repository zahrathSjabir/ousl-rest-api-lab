
package com.ousl_lab.demo;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class StudentControllerTests {

    private StudentService studentService;
    private StudentController studentController;

    @BeforeEach
    void setUp() {
        studentService = mock(StudentService.class);
        studentController = new StudentController(studentService);
    }

    @Test
    void testAddStudent() {
        StudentRequest request = new StudentRequest(
                "OUSL001",
                "Kamal Perera",
                "kamal@example.com",
                "Computer Science"
        );

        Student savedStudent = new Student(
                "OUSL001",
                "Kamal Perera",
                "kamal@example.com",
                "Computer Science"
        );

        when(studentService.addStudent(any(Student.class)))
                .thenReturn(savedStudent);

        Student result = studentController.addStudent(request);

        assertEquals("Kamal Perera", result.getName());
        verify(studentService).addStudent(any(Student.class));
    }

    @Test
    void testGetAllStudents() {
        List<Student> students = List.of(
                new Student(
                        "OUSL001",
                        "Kamal Perera",
                        "kamal@example.com",
                        "Computer Science"
                )
        );

        when(studentService.getAllStudents()).thenReturn(students);

        List<Student> result = studentController.getAllStudents();

        assertEquals(1, result.size());
        verify(studentService).getAllStudents();
    }

    @Test
    void testGetStudentById() {
        Student student = new Student(
                "OUSL001",
                "Kamal Perera",
                "kamal@example.com",
                "Computer Science"
        );

        when(studentService.getStudentById(1L)).thenReturn(student);

        Student result = studentController.getStudentById(1L);

        assertEquals("OUSL001", result.getStudentId());
        verify(studentService).getStudentById(1L);
    }

    @Test
    void testUpdateStudent() {
        StudentRequest request = new StudentRequest(
                "OUSL001",
                "Kamal Updated",
                "kamal.updated@example.com",
                "Software Engineering"
        );

        Student updatedStudent = new Student(
                "OUSL001",
                "Kamal Updated",
                "kamal.updated@example.com",
                "Software Engineering"
        );

        when(studentService.updateStudent(any(Long.class), any(Student.class)))
                .thenReturn(updatedStudent);

        Student result = studentController.updateStudent(1L, request);

        assertEquals("Kamal Updated", result.getName());
        assertEquals("Software Engineering", result.getCourse());

        verify(studentService).updateStudent(any(Long.class), any(Student.class));
    }

    @Test
    void testDeleteStudent() {
        studentController.deleteStudent(1L);

        verify(studentService).deleteStudent(1L);
    }
}
