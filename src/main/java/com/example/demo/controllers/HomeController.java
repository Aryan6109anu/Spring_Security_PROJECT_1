package com.example.demo.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController {

    // ✅ Public pages (no login required)
    @GetMapping("/")
    public String indexPage() {
        return "index";  // index.html (home page)
    }

    @GetMapping("/home")
    public String homePage() {
        return "home";  // home.html
    }

    @GetMapping("/about")
    public String aboutPage() {
        return "about"; // about.html
    }

    // ✅ Secured pages (need login)
    @GetMapping("/login")
    public String loginPage(@RequestParam(value = "error", required = false) String error,
                            @RequestParam(value = "logout", required = false) String logout,
                            Model model) {
        if(error != null) {
            model.addAttribute("errorMsg", "Invalid username or password! ❌");
        }
        if(logout != null) {
            model.addAttribute("msg", "You have been logged out successfully ✅");
        }
        return "login"; // login.html
    }


    @GetMapping("/welcome")
    public String welcomePage() {
        return "welcome";
    }

    @GetMapping("/admin/dashboard")
    public String adminPage() {
        return "admin-dashboard";
    }

    @GetMapping("/user/profile")
    public String userPage() {
        return "user-profile";
    }
}