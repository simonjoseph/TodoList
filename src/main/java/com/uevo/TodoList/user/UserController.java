package com.uevo.TodoList.user;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import at.favre.lib.crypto.bcrypt.BCrypt;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private IUserRepository userRepository;
    
    @PostMapping("/")
    public ResponseEntity createUsers(@RequestBody UserModel user){

        var existsUser = this.userRepository.findByUsername(user.getUsername());

        if(existsUser != null){
            System.out.println("User already exists");
            return ResponseEntity.status(400).body(null);
        }

        var passwordHash = BCrypt.withDefaults().hashToString(12, user.getPassword().toCharArray());

        user.setPassword(passwordHash);

        var userCreated = this.userRepository.save(user);
        return ResponseEntity.status(201).body((userCreated));
    }

}
