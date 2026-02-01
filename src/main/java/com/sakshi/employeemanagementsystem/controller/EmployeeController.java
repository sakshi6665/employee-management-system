package com.sakshi.employeemanagementsystem.controller;

import com.sakshi.employeemanagementsystem.model.Employee;
import com.sakshi.employeemanagementsystem.service.EmployeeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    // DASHBOARD
    @GetMapping("/")
    public String dashboard(Model model) {
        model.addAttribute("employees", service.getAllEmployees());
        model.addAttribute("employee", new Employee());
        return "dashboard";
    }

    // ADD
    @PostMapping("/add")
    public String addEmployee(@ModelAttribute Employee employee, Model model) {

        if (employee.getName() == null || employee.getName().isEmpty()
                || employee.getSalary() <= 0) {

            model.addAttribute("error", "Invalid employee details");
            model.addAttribute("employees", service.getAllEmployees());
            return "dashboard";
        }

        service.addEmployee(employee);
        return "redirect:/";
    }

    // EDIT PAGE (THIS FIXES WHITE PAGE)
    @GetMapping("/edit/{id}")
    public String editEmployee(@PathVariable int id, Model model) {

        Employee emp = service.getEmployeeById(id);

        if (emp == null) {
            return "redirect:/";
        }

        model.addAttribute("employee", emp);
        return "edit";
    }

    // UPDATE
    @PostMapping("/update")
    public String updateEmployee(@ModelAttribute Employee employee) {
        service.updateEmployee(employee);
        return "redirect:/";
    }

    // DELETE
    @GetMapping("/delete/{id}")
    public String deleteEmployee(@PathVariable int id) {
        service.deleteEmployee(id);
        return "redirect:/";
    }

    // SEARCH
    @GetMapping("/search")
    public String search(@RequestParam String keyword, Model model) {
        model.addAttribute("employees", service.searchEmployee(keyword));
        model.addAttribute("employee", new Employee());
        return "dashboard";
    }
}
