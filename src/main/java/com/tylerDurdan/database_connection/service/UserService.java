package com.tylerDurdan.database_connection.service;

import com.tylerDurdan.database_connection.model.User;
import com.tylerDurdan.database_connection.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final UserRepository repo;
    private final PasswordEncoder encoder;


    // constructor injection
    public UserService(UserRepository repo, PasswordEncoder encoder){
        this.repo = repo;
        this.encoder = encoder;
    }


    public User SaveUser( User u){
        u.setPassword(encoder.encode(u.getPassword()));
        return repo.save(u);
    }

    public List<User> getAllUsers(){
        return repo.findAll();
    }

    public boolean login( String name, String password){
        User user =  repo.findByName(name);
        if( user == null){
            return false;
        }
        return encoder.matches(password, user.getPassword());
    }

}
