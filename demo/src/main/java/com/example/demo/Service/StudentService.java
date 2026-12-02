
package com.example.demo.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.DAO.StudentDAO;
import com.example.demo.model.StudentEntity;

@Service
public class StudentService {

    private final StudentDAO dao;

    public StudentService(StudentDAO dao) {
        this.dao = dao;
    }

    // add student
    public StudentEntity addStudent(StudentEntity student) {
        return dao.saveStudent(student);
    }

    // get all students
    public List<StudentEntity> getAllStudents() {
        return dao.getAllStudents();
    }

    // get student by id
    public StudentEntity getStudentById(int id) {
        return dao.getStudentById(id);
    }

    // delete student
    public void deleteStudent(int id) {
        dao.deleteStudent(id);
    }

    // update student
    public StudentEntity updateStudent(int id, StudentEntity student) {
        return dao.updateStudent(id, student);
    }

    // search by department
    public List<StudentEntity> getStudentsByDepartment(String department) {
        return dao.getStudentsByDepartment(department);
    }

    // search by fee status
    public List<StudentEntity> getStudentsByFeeStatus(String feeStatus) {
        return dao.getStudentsByFeeStatus(feeStatus);
    }

}
