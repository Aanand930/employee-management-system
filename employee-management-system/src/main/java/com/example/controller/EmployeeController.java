
package com.example.controller;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.entity.Employee;
import com.example.service.EmployeeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(
            EmployeeService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Employee>
    createEmployee(
            @Valid
            @RequestBody Employee employee) {

        return ResponseEntity.ok(
                service.saveEmployee(employee));
    }

    @GetMapping
    public List<Employee> getAllEmployees() {

        return service.getAllEmployees();
    }

    @GetMapping("/{id}")
    public Employee getEmployee(
            @PathVariable Long id) {

        return service
                .getEmployeeById(id);
    }

    @PutMapping("/{id}")
    public Employee updateEmployee(
            @PathVariable Long id,
            @RequestBody Employee employee) {

        return service
                .updateEmployee(id,
                        employee);
    }

    @DeleteMapping("/{id}")
    public String deleteEmployee(
            @PathVariable Long id) {

        service.deleteEmployee(id);

        return "Employee Deleted";
    }

    @GetMapping("/department/{department}")
    public List<Employee>
    getByDepartment(
            @PathVariable
            String department) {

        return service
                .getEmployeeByDepartment(
                        department);
    }

    @GetMapping("/search/{name}")
    public List<Employee>
    searchEmployee(
            @PathVariable String name) {

        return service.searchEmployee(
                name);
    }
}