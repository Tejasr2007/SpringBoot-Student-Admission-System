
package com.example.demo.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Service.StudentService;
import com.example.demo.model.StudentEntity;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    public final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    // add student
    @PostMapping
    public StudentEntity addStudent(@RequestBody StudentEntity student) {
        return service.addStudent(student);
    }

    // get all students
    @GetMapping
    public List<StudentEntity> getAllStudents() {
        return service.getAllStudents();
    }

    // get student by id
    @GetMapping("/{id}")
    public StudentEntity getStudentById(@PathVariable int id) {
        return service.getStudentById(id);
    }

    // delete student
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable int id) {
        try {
            service.deleteStudent(id);
            return "Deleted Successfully";
        } catch (Exception e) {
            return "Error";
        }
    }

    // update student
    @PutMapping("/{id}")
    public StudentEntity updateStudent(@PathVariable int id,
            @RequestBody StudentEntity student) {
        return service.updateStudent(id, student);
    }

    // search by department
    @GetMapping("/department/{department}")
    public List<StudentEntity> getStudentsByDepartment(@PathVariable String department) {
        return service.getStudentsByDepartment(department);
    }

    // search by fee status
    @GetMapping("/fee-status/{status}")
    public List<StudentEntity> getStudentsByFeeStatus(@PathVariable String status) {
        return service.getStudentsByFeeStatus(status);
    }

}
