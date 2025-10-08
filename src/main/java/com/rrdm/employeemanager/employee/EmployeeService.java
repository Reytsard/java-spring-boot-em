package com.rrdm.employeemanager.employee;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.logging.Logger;

@Service
public class EmployeeService {

    EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public String getTestString() {
        List<Employee> list = (List<Employee>) employeeRepository.findAll();
        System.out.println(list.size());
        return "Test String";
    }

    public List<Employee> findAll() {
        return (List<Employee>) employeeRepository.findAll();
    }

    void createEmployee(Employee employee){
        this.employeeRepository.save(employee);
    }
}
