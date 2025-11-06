package org.example.crud_sb.controller;

import org.example.crud_sb.entity.User;
import org.example.crud_sb.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }


    @GetMapping("/")
    public String getUsers(Model model) {
        model.addAttribute("users", userService.findAll());
        return "users";
    }

    @PostMapping("/")
    public String deleteUser(@RequestParam int id) {
        userService.delete(id);
        return "redirect:/";
    }

    @GetMapping("/edit")
    public String getEditPage(@RequestParam int id, Model model) {
        model.addAttribute("users", userService.findById(id));
        return "edit";
    }

    @PostMapping("/edit")
    public String updateUser(@ModelAttribute User user) {
        userService.update(user);
        return "redirect:/";
    }

    @GetMapping("/addUser")
    public String addUser(Model model) {
        model.addAttribute("users", new User());
        return "addUser";
    }

    @PostMapping("/addUser")
    public String addUser(@ModelAttribute User user) {
        userService.save(user);
        return "redirect:/";
    }
}
