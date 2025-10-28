package com.balaji.service;

import com.balaji.Jpa.UserRepository;
import com.balaji.dto.UserDto;
import com.balaji.entity.User;
import com.balaji.exception.ResourseNotFoundException;
import com.balaji.mapper.UserMapper;
import org.springframework.stereotype.Service;
import java.util.List;


@Service
public class UserServiceImpl implements UserService{

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserServiceImpl(UserRepository userRepository,UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    @Override
    public User createUser(User user) {
     return   userRepository.save(user);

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
