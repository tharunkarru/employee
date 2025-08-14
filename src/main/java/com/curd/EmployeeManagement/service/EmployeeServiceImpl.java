package com.curd.EmployeeManagement.service;

import com.curd.EmployeeManagement.model.Employee;
import com.curd.EmployeeManagement.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeServiceImpl implements EmployeeServiceInf {
    @Autowired
    EmployeeRepository emrepo;

    @Override
    public Employee create(Employee employee) {
        return emrepo.save(employee);
    }

    @Override
    public List<Employee> get() {
        return emrepo.findAll();
    }

    @Override
    public Employee idEmployee() {
        return null;
    }

    @Override
    public Employee idEmployee(long id) {
        Optional<Employee> e= emrepo.findById(id);
        return e.get();
    }
}
