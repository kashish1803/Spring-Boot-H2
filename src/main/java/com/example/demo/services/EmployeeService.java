package com.example.demo.services;

import com.example.demo.model.Employee;
import com.example.demo.repo.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository repo;

    public List<Employee> getAll() {
        return repo.findAll();
    }

    public Optional<Employee> getById(int id) {
        return repo.findById(id);
    }

    public Employee add(Employee emp) {
        return repo.save(emp);
    }

    public Employee update(Employee emp) {
        return repo.save(emp);
    }

    public String delete(int id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return "Employee deleted successfully with ID: " + id;
        } else {
            throw new RuntimeException("Employee not found with ID: " + id);
        }
    }

}
