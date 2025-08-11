package com.example.demo.integration;

import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest // demare le context spring : creation des beans, injection des composant ...
@ActiveProfiles("it") // choisir le profile "it" pour lancer le context spring
class UserServiceIT {

    @Autowired
    UserService userService;

    @Autowired
    UserRepository userRepository;

    @BeforeEach
    void setup() {
        userRepository.deleteAll();
        userRepository.save(new User(null, "Alice", "alice@example.com"));
    }

    @Test
    void testFindUserFromDb() {
        Optional<User> user = userService.findById(1L);
        assertTrue(user.isPresent());
        assertEquals("Alice", user.get().getName());
    }
}
