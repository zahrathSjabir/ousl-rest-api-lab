
package com.ousl_lab.demo;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
class StudentServiceTests {

    @Autowired
    private StudentService studentService;

    @Autowired
    private StudentRepository studentRepository;

    @BeforeEach
    void setUp() {
        studentRepository.deleteAll();
    }

    @Test
    void testStudentCRUDOperations() {

        // 1. Add a student
        Student student = new Student(
                "OUSL001",
                "Kamal Perera",
                "kamal@example.com",
                "Computer Science"
        );

        Student savedStudent = studentService.addStudent(student);

        assertNotNull(savedStudent.getId());
        assertEquals("Kamal Perera", savedStudent.getName());

        // 2. Retrieve all students
        List<Student> students = studentService.getAllStudents();

        assertEquals(1, students.size());

        // 3. Retrieve a student by ID
        Student foundStudent =
                studentService.getStudentById(savedStudent.getId());

        assertEquals("OUSL001", foundStudent.getStudentId());

        // 4. Update the student
        Student updatedStudent = new Student(
                "OUSL001",
                "Kamal Updated",
                "kamal.updated@example.com",
                "Software Engineering"
        );

        Student result = studentService.updateStudent(
                savedStudent.getId(),
                updatedStudent
        );

        assertEquals("Kamal Updated", result.getName());
        assertEquals("Software Engineering", result.getCourse());

        // 5. Delete the student
        studentService.deleteStudent(savedStudent.getId());

        assertEquals(0, studentService.getAllStudents().size());
    }
}
