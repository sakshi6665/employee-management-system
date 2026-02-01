package com.sakshi.employeemanagementsystem.service;

import com.sakshi.employeemanagementsystem.model.Employee;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EmployeeService {

    private final List<Employee> employees = new ArrayList<>();

    public List<Employee> getAllEmployees() {
        return employees;
    }

    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    public Employee getEmployeeById(int id) {
        return employees.stream()
                .filter(emp -> emp.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public void updateEmployee(Employee updatedEmployee) {
        Employee existing = getEmployeeById(updatedEmployee.getId());
        if (existing != null) {
            existing.setName(updatedEmployee.getName());
            existing.setSalary(updatedEmployee.getSalary());
        }
    }

    public void deleteEmployee(int id) {
        employees.removeIf(emp -> emp.getId() == id);
    }

    public List<Employee> searchEmployee(String keyword) {
        List<Employee> result = new ArrayList<>();
        for (Employee emp : employees) {
            if (emp.getName().toLowerCase().contains(keyword.toLowerCase())) {
                result.add(emp);
            }
        }
        return result;
    }
}
