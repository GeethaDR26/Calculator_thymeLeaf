package com.geetha.thymleaf.calculator;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class CalculatorController {

    @GetMapping("/")
    public String home() {
        return "index"; // loads index.html
    }

    @PostMapping("/calculate")
    public String calculate(
            @RequestParam double num1,
            @RequestParam double num2,
            @RequestParam String operation,
            Model model) {

        double result = 0;
        String symbol = "";

        switch (operation) {
            case "add":
                result = num1 + num2;
                symbol = "+";
                break;
            case "sub":
                result = num1 - num2;
                symbol = "-";
                break;
            case "mul":
                result = num1 * num2;
                symbol = "×";
                break;
            case "div":
                result = (num2 != 0) ? num1 / num2 : 0;
                symbol = "÷";
                break;
        }

        model.addAttribute("num1", num1);
        model.addAttribute("num2", num2);
        model.addAttribute("operation", symbol);
        model.addAttribute("result", result);

        return "index";
    }
}

