package com.tylerDurdan.database_connection.controller;

import com.tylerDurdan.database_connection.model.User;
import com.tylerDurdan.database_connection.repository.UserRepository;
import com.tylerDurdan.database_connection.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
public class UserController {

    private final UserService service;

    // constructor Injection
    public UserController( UserService service){
        this.service = service;
    }


    @GetMapping("/users")
    public List<User> getUser(){
        return service.getAllUsers();
    }


    @PostMapping("/users")
    public String addUser( @RequestBody User u){
        service.SaveUser(u);
        return "User added";
    }
    @PostMapping("/login")
    public String login(@RequestBody User u) {

        boolean isValid = service.login(u.getName(), u.getPassword());

        if (isValid) {
            return "Login Success";
        } else {
            return "Invalid Credentials";
        }
    }
//    @GetMapping("/test")
//    public String test() {
//        return "working";
//    }
}
