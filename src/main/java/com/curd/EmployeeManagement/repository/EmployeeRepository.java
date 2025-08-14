package com.curd.EmployeeManagement.repository;

import com.curd.EmployeeManagement.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface
EmployeeRepository extends JpaRepository<Employee, Long> {
}
