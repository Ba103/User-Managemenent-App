package com.balaji.controller;

import com.balaji.entity.User;
import com.balaji.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserRestController {

    private final UserService userService;

    public UserRestController(UserService userService) {
        this.userService = userService;
    }
    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody User user){
        User user1 = userService.createUser(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(user1);
    }
    @GetMapping("/user/{id}")
    public ResponseEntity<User> findByID(@PathVariable Long id){
        User userById = userService.getUserById(id);
        return ResponseEntity.ok(userById);
    }
    @GetMapping("/allUsers")
    public ResponseEntity<List<User>> findAllUsers(){
        List<User> allUsers = userService.getAllUsers();
        return ResponseEntity.ok(allUsers);
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteUserById(@PathVariable Long id){
         userService.deleteUserById(id);
        return ResponseEntity.ok("user deleted success..!");
    }
}
