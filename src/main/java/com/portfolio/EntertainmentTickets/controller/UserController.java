package com.portfolio.EntertainmentTickets.controller;


import com.portfolio.EntertainmentTickets.model.User;
import com.portfolio.EntertainmentTickets.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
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
    //Rota PUT para atualizar um usúario existente
    @PutMapping("/{id}")
    public ResponseEntity<User> update(@PathVariable Long id, @RequestBody User userUpdated) {
        return userRepository.findById(id)
                .map(existingUser -> {
                    //atualiza os campos com os novos dados
                    existingUser.setFullName(userUpdated.getFullName());
                    existingUser.setEmail(userUpdated.getEmail());
                    existingUser.setPasswordHash(userUpdated.getPasswordHash());

                    User userSaved = userRepository.save(existingUser);
                    return ResponseEntity.ok(userSaved);
                })
                .orElse(ResponseEntity.notFound().build()); //retorna 404
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete (@PathVariable Long id) {
        if (userRepository.existsById(id)){
            userRepository.deleteById(id);
            return ResponseEntity.noContent().build(); //retorna 204
        }
        return ResponseEntity.notFound().build(); //retorna 404
    }
}
