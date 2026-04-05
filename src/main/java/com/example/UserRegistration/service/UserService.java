package com.example.UserRegistration.service;

import com.example.UserRegistration.entity.SimpleUser;
import com.example.UserRegistration.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.ModelAttribute;

@Service
public class UserService {

    @Autowired
    UserRepository userRepository;

    public void saveUser(SimpleUser simpleUser) {
        userRepository.save(simpleUser);
    }
}
