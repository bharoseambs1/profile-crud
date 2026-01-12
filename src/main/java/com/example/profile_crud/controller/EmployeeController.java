package com.example.profile_crud.controller;

import com.example.profile_crud.entity.Employee;
import com.example.profile_crud.service.EmployeeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
@Tag(name = "Employee API", description = "CRUD operations for employees")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    // CREATE
    @PostMapping
    @Operation(summary = "Create a new employee")
    public Employee create(@RequestBody Employee employee) {
        return service.save(employee);
    }

    // READ ALL
    @GetMapping
    @Operation(summary = "Get all employees")
    public List<Employee> getAll() {
        return service.getAll();
    }

    // READ BY ID
    @GetMapping("/{id}")
    @Operation(summary = "Get employee by ID")
    public Employee getById(@PathVariable Long id) {
        return service.getById(id);
    }

    // UPDATE
    @PutMapping("/{id}")
    public Employee update(
            @PathVariable Long id,
            @RequestBody Employee employee) {
        return service.update(id, employee);
    }

    // DELETE
    @DeleteMapping("/{id}")
    @Operation(summary = "Delete employee by ID")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "Employee deleted with id " + id;
    }
}