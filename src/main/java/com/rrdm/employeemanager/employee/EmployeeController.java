package com.rrdm.employeemanager.employee;


import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {


    EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping("/get")
    String getTestString() {
        return this.employeeService.getTestString();
    }

    @GetMapping("/all")
    List<Employee> findAll() {
        try {

            return this.employeeService.findAll();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    @PostMapping("/create")
    @ResponseStatus(HttpStatus.CREATED)
    void createEmployee(@RequestBody Employee employee){
        this.employeeService.createEmployee(employee);
    }

}
