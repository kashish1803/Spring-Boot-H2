package com.example.demo.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.Employee;
import com.example.demo.services.EmployeeService;

import jakarta.validation.Valid;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
public class EmployeeController {

    @Autowired
    private EmployeeService service;

    // Get all employees
    @GetMapping("/getAllEmployee")
    public List<Employee> getAllEmployee() {
        return service.getAll();
    }

    // Get employee by ID
    @GetMapping("/getAllEmployee/{id}")
    public Optional<Employee> getAllEmployeebyID(@PathVariable int id) {
        return service.getById(id);
    }

    // Add a new employee
    @PostMapping("/addEmployee")
    public Employee addEmployee(@Valid @RequestBody Employee employee) {
        return service.add(employee);
    }

    // Update existing employee
    @PutMapping("/updateEmployee/{id}")
    public Employee updateEmployee(@PathVariable int id, @RequestBody Employee updatedEmployee) {
        updatedEmployee.setId(id);  // force ID from path
        return service.update(updatedEmployee);
    }


    @DeleteMapping("/deleteEmployee/{id}")
    public String deleteEmployee(@PathVariable int id) {
        return service.delete(id);
    }


    
}
