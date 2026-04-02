package com.proconnect3.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.proconnect3.model.User;
import com.proconnect3.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository repo;

    public String register(User user) {
        repo.save(user);
        return "User Registered Successfully";
    }

    public User login(String email, String password) {   // ✅ fixed

        User user = repo.findByEmail(email);

        if (user == null) {
            return null;
        }

        if (user.getPassword() != null && user.getPassword().equals(password)) {
            return user;
        }

        return null;
    }
}