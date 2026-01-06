package com.example.myapp.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.myapp.dto.LoginRequest;
import com.example.myapp.dto.SignupRequest;
import com.example.myapp.model.User;
import com.example.myapp.repo.UserRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@CrossOrigin(origins ="*")
@RestController
@RequestMapping("/api")
public class AuthController {

    @Autowired
    UserRepository db;

    @PostMapping("/signup")
    public String m(@RequestBody SignupRequest sd){
        User data=new User();
        data.setName(sd.getName());
        data.setEmail(sd.getEmail());
        data.setPassword(sd.getPassword());

        db.save(data);
        
        return "Sign Up Success "+sd.toString();
    }
    @PostMapping("/login")
    public String login(@RequestBody LoginRequest data){
        User user=db.findByEmail(data.getEmail())
        .orElseThrow(() -> new RuntimeException("User Not Found"));

        if(!user.getPassword().equals(data.getPassword())){
            throw new RuntimeException("Incorrect Password");
        }
        return "Login Succcessful";
    }
    @GetMapping("/data")
    public List<User> getData() {
        return db.findAll();
    }
    

}
