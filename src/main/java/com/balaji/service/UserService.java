package com.balaji.service;

import com.balaji.dto.UserDto;
import com.balaji.entity.User;

import java.util.List;

public interface UserService {

    public User createUser(User user);

    public User getUserById(Long id);

    public List<User> getAllUsers();

    public String deleteUserById(Long id);
}
