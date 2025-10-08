package com.example.demo.api.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.api.model.User;
import com.example.demo.service.UserService;

@RestController
public class UserController {
    
    private UserService userService;
    @Autowired

    public UserController(UserService userservice){
        this.userService=userservice;
    }
    @GetMapping("/user") //can make get Calls
    public User getUser(@RequestParam Integer id){
        Optional<User> user= userService.getUser(id); 

        if(user.isPresent()){
            return (User) user.get();
        }
        return null;
         
    }
}
