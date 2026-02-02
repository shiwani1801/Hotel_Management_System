package com.example.user.service.controller;

import com.example.user.service.entity.User;
import com.example.user.service.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

//    @RequestBody used to convert josn object to user object
    //create

    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody User user){

        User user1 = userService.saveUser(user);

        return ResponseEntity.status(HttpStatus.CREATED).body(user1);
    }

    //single user get

    @GetMapping("/{userId}")
    public  ResponseEntity<User> getSingleUser(@PathVariable String userId){
       return ResponseEntity.ok( userService.getUser(userId));
    }

    // get all user

    @GetMapping
    public ResponseEntity<List<User>> getAllUser(){
       return ResponseEntity.ok( userService.getAllUser());
    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<String> deleteUserById(
            @PathVariable  String userId){
        return ResponseEntity.ok(userService.deleteUserById(userId));
    }

    @PutMapping("/{userId}")
  public ResponseEntity<User>   updateUserById(
          @RequestBody User user, @PathVariable String userId){

        return ResponseEntity.ok(userService.updateUserById(user,userId));
    }
}
