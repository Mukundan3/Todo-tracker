package com.example.Project.service;

import com.example.Project.domain.User;

public interface UserService {

    // 1. Registration Method
    User registerUser(User user);

    // 2. Login Method (Corrected)
    // It takes two String arguments: the username and the password,
    // and returns a User object (or null/throws an exception if login fails).
    User loginUser(String username, String password);
}