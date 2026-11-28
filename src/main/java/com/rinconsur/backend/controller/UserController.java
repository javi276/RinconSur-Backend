package com.rinconsur.backend.controller;

import com.rinconsur.backend.model.User;
import com.rinconsur.backend.repository.UserRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*")
public class UserController {

    private final UserRepository repository;

    public UserController(UserRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<User> listarUsuarios() {
        return repository.findAll();
    }

    @PostMapping
    public User registrarUsuario(@RequestBody User user) {
        user.setId(null);
        return repository.save(user);
    }
}
