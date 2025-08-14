package com.curd.EmployeeManagement.service;

import com.curd.EmployeeManagement.model.Employee;

import java.util.List;

public interface EmployeeServiceInf {
    Employee create(Employee employee);

    List<Employee> get();

    Employee idEmployee();

    Employee idEmployee(long id);
}
