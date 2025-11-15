package com.leguemate.LegueMate.Controller;

import com.leguemate.LegueMate.DAO.UserDAO;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class LoginController {

    @GetMapping("/login")
    public String loginLander(Model model){
        model.addAttribute("user",new UserDAO());
        return "login";
    }

    @PostMapping("/validateLogin")
    public String loginValidator(@ModelAttribute("user") UserDAO user){
        System.out.println("User: "+user.getUserName()+" Password: "+user.getPassword());
        return "userProfile";
    }

}
