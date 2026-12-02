
package com.example.demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.StudentEntity;

public interface StudentRepository extends JpaRepository<StudentEntity, Integer> {

    // search students by department
    List<StudentEntity> findByDepartment(String department);

    // search students by fee status
    List<StudentEntity> findByFeeStatus(String feeStatus);

}
