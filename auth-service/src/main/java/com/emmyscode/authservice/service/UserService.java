package com.emmyscode.authservice.service;

import com.emmyscode.authservice.model.User;
import org.springframework.stereotype.Service;
import com.emmyscode.authservice.repository.UserRepository;

import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }


    public Optional<User> findByEmail(String email) {
        return userRepository.findByEmail(email);
    }
}
