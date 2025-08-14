package com.curd.EmployeeManagement.controller;

import com.curd.EmployeeManagement.model.Employee;
import com.curd.EmployeeManagement.service.EmployeeServiceInf;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
//@RequestMapping("/api/v1/employees")
public class EmployeeController {
    @Autowired
    EmployeeServiceInf empser;

    @PostMapping
    public Employee createEmployee(@RequestBody Employee employee){
        return empser.create(employee);
    }
    @GetMapping
    public List<Employee> getEmployee(){
        return empser.get();
    }
    @GetMapping("/getbyid/{id}")
    public Employee getEmployeeById(@PathVariable long id) {
        return empser.idEmployee();
    }

}
