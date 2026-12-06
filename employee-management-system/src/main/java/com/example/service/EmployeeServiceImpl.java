package com.example.service;


import java.util.List;

import org.springframework.stereotype.Service;

import com.example.entity.Employee;
import com.example.exception.ResourceNotFoundException;
import com.example.repository.EmployeeRepository;

@Service
public class EmployeeServiceImpl
        implements EmployeeService {

    private final EmployeeRepository repository;

    public EmployeeServiceImpl(
            EmployeeRepository repository) {
        this.repository = repository;
    }

    @Override
    public Employee saveEmployee(
            Employee employee) {

        return repository.save(employee);
    }

    @Override
    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }

    @Override
    public Employee getEmployeeById(
            Long id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Employee not found"));
    }

    @Override
    public Employee updateEmployee(
            Long id,
            Employee employee) {

        Employee emp =
                getEmployeeById(id);

        emp.setFirstName(
                employee.getFirstName());

        emp.setLastName(
                employee.getLastName());

        emp.setEmail(
                employee.getEmail());

        emp.setDepartment(
                employee.getDepartment());

        emp.setSalary(
                employee.getSalary());

        return repository.save(emp);
    }

    @Override
    public void deleteEmployee(Long id) {

        Employee employee =
                getEmployeeById(id);

        repository.delete(employee);
    }

    @Override
    public List<Employee>
    getEmployeeByDepartment(
            String department) {

        return repository
                .findByDepartment(department);
    }

    @Override
    public List<Employee>
    searchEmployee(
            String name) {

        return repository
                .findByFirstNameContaining(
                        name);
    }
}
