package com.example.user.service.services;

import com.example.user.service.entity.User;
import org.jspecify.annotations.Nullable;

import java.util.List;

public interface UserService {

    //user operation

    //create

    User saveUser(User user);

    //get all user
    List<User> getAllUser();

    //get single user of given userId
    User getUser(String userId);

    //delete

   String deleteUserById(String userId);

     User updateUserById(User user, String userId);
    //update

}
