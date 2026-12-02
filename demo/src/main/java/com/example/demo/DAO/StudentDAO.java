
package com.example.demo.DAO;

import java.util.List;

import org.springframework.stereotype.Component;

import com.example.demo.Repository.StudentRepository;
import com.example.demo.model.StudentEntity;

@Component
public class StudentDAO {

    private final StudentRepository repository;

    public StudentDAO(StudentRepository repository) {
        this.repository = repository;
    }

    // insert a new student
    public StudentEntity saveStudent(StudentEntity student) {
        return repository.save(student);
    }

    // get all students
    public List<StudentEntity> getAllStudents() {
        return repository.findAll();
    }

    // get student by id
    public StudentEntity getStudentById(int id) {
        return repository.findById(id).orElseThrow();
    }

    // delete student by id
    public void deleteStudent(int id) {
        repository.deleteById(id);
    }

    // update student details
    public StudentEntity updateStudent(int id, StudentEntity student) {

        StudentEntity oldData = repository.findById(id).orElseThrow();

        oldData.setStudentName(student.getStudentName());
        oldData.setEmail(student.getEmail());
        oldData.setPhoneNumber(student.getPhoneNumber());
        oldData.setDepartment(student.getDepartment());
        oldData.setYear(student.getYear());
        oldData.setAdmissionDate(student.getAdmissionDate());
        oldData.setFeeStatus(student.getFeeStatus());

        return repository.save(oldData);
    }

    // search students by department
    public List<StudentEntity> getStudentsByDepartment(String department) {
        return repository.findByDepartment(department);
    }

    // search students by fee status
    public List<StudentEntity> getStudentsByFeeStatus(String feeStatus) {
        return repository.findByFeeStatus(feeStatus);
    }

}
