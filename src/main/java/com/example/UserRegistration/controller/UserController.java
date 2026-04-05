package com.example.UserRegistration.controller;

import com.example.UserRegistration.entity.SimpleUser;
import com.example.UserRegistration.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class UserController {

    @Autowired
    UserService userService;

    @RequestMapping("/")
    public String showRegistrationForm(Model model) {
        model.addAttribute("simpleUser", new SimpleUser());
        return "userregistrartion";
    }

    @RequestMapping("/register")
    public String registerUser(@ModelAttribute @Valid SimpleUser simpleUser, BindingResult result) {
        if (result.hasErrors()) {
            return "userregistrartion";
        }
        userService.saveUser(simpleUser);
        return "success";
    }
}
