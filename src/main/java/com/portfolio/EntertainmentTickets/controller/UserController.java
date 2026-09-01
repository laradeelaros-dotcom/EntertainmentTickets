package com.portfolio.EntertainmentTickets.controller;


import com.portfolio.EntertainmentTickets.model.User;
import com.portfolio.EntertainmentTickets.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    //Rota GET para listar os usuários
    @GetMapping
    public List<User> listAll(){
        return userRepository.findAll();
    }
    //Rota POST para cadastrar um usuário
    @PostMapping
    public User register(@RequestBody User newUser) {
        return userRepository.save(newUser);
    }
}
