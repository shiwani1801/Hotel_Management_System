package com.example.user.service.services;

import com.example.user.service.entity.User;
import com.example.user.service.exception.ResourceNotFoundException;
import com.example.user.service.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class UserServiceImpl implements UserService{

    @Autowired
   private UserRepository userRepository;

    @Override
    public User saveUser(User user) {

        String randomUserId = UUID.randomUUID().toString();

        user.setUserId(randomUserId);

        return userRepository.save(user);
    }

    @Override
    public List<User> getAllUser() {
        return userRepository.findAll();
    }

    @Override
    public User getUser(String userId) {
        return userRepository.findById(userId).orElseThrow(()->new ResourceNotFoundException("User with given id is not found on server !!"+userId));
    }

    @Override
    public String deleteUserById(String userId) {
        User user = getUser(userId);
        userRepository.delete(user);
        return "User Deleted Successfully";
    }

    @Override
    public User updateUserById(User user, String userId) {
        User user1 = getUser(userId);
        System.out.println(user1);

//        user1.setUserId(user.getUserId());
        user1.setName(user.getName());
        user1.setEmail(user.getEmail());
        user1.setAbout(user.getAbout());

       return userRepository.save(user1);
    }

}
