package com.balaji.service;

import com.balaji.Jpa.UserRepository;
import com.balaji.entity.User;
import com.balaji.exception.ResourseNotFoundException;
import org.springframework.stereotype.Service;
import java.util.List;


@Service
public class UserServiceImpl implements UserService{

    private final UserRepository userRepository;


    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public User createUser(User user) {
        User savedUser = userRepository.save(user);
        return savedUser;
    }

    @Override
    public User getUserById(Long id) {
     return userRepository.findById(id)
             .orElseThrow(() ->new ResourseNotFoundException("user not found: " + id));

    }

    @Override
    public List<User> getAllUsers() {
      return userRepository.findAll();

    }

    @Override
    public String deleteUserById(Long id) {
        userRepository.deleteById(id);
        return "User deleted successfully " +id;
    }
}
