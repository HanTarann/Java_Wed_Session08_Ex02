package org.example.session08_baitap02.controller;

import jakarta.validation.Valid;
import org.example.session08_baitap02.dto.EmployeeDto;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/hr")
public class EmployeeController {
    @GetMapping("/add-employee")
    public String showForm(Model model) {
        model.addAttribute("employee", new EmployeeDto());
        return "employee-form";
    }
    @PostMapping("/add-employee")
    public String saveEmployee(
            @Valid @ModelAttribute("employee") EmployeeDto employee,
            BindingResult bindingResult,
            Model model) {

        if (bindingResult.hasErrors()) {
            return "employee-form";
        }
        System.out.println("Lưu nhân viên thành công: " + employee.getName());

        return "redirect:/hr/success";
    }
    @GetMapping("/success")
    @ResponseBody
    public String success() {
        return "Thêm nhân viên thành công!";
    }
}