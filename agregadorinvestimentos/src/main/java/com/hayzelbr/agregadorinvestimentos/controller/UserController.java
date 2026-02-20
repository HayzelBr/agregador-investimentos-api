package com.hayzelbr.agregadorinvestimentos.controller;


import com.hayzelbr.agregadorinvestimentos.entity.User;
import com.hayzelbr.agregadorinvestimentos.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/v1/users")
public class UserController {

    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<User>  createUser(@RequestBody CreateUserDto createUserDto) {
        //
       var userID = userService.createUser(createUserDto);
       return ResponseEntity.created(URI.create("/v1/users" + userID.toString())).build();
    }

    @GetMapping("/{userId}")
    public ResponseEntity<User>  getUserById(@PathVariable("userId") String userId) {
        var user = userService.getUserById(userId);
        if(user.isPresent()) {
            return ResponseEntity.ok(user.get());
        }else  {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping
    public ResponseEntity<List<User>> listUsers() {

        var users = userService.listUsers();

        return ResponseEntity.ok(users);
    }

    @PutMapping("/{userId}")
    public ResponseEntity<Void> updateByUserId(@PathVariable("userId") String userId, @RequestBody UpdateUserDto updateUserDto) {
        userService.updateUserById(userId, updateUserDto);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<Void> deleteUserById(@PathVariable("userId") String userId) {

        userService.deleteUserById(userId);
        return ResponseEntity.noContent().build();
    }

}
