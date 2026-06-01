package com.example.b1.controller;

import com.example.b1.model.Employee;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/employees")
public class EmployeeController {

    @GetMapping
    public List<Employee> getAllEmployees() {
        List<Employee> employees = new ArrayList<>();

        employees.add(new Employee(1L, "Nguyễn Công Hưởng", 5000.0));
        employees.add(new Employee(2L, "Phạm Tuấn Bình", 5000.0));
        employees.add(new Employee(3L, "Phan Thuận Thành", 6000.0));

        return employees;
    }
}