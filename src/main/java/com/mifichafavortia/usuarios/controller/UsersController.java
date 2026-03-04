package com.mifichafavortia.usuarios.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mifichafavortia.usuarios.service.UsersService;
import com.mifichafavortia.usuarios.dto.UsersRequestDTO;
import com.mifichafavortia.usuarios.dto.UsersResponseDTO;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/users")
public class UsersController {
    @Autowired
    private final UsersService usersService;
    @GetMapping
    public ResponseEntity <List<UsersResponseDTO>> getUsers(){
        try {
            List<UsersResponseDTO> response = usersService.getUsers();
            return ResponseEntity.status(HttpStatus.FOUND).body(response);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
        }
    }

 @GetMapping("/{id}")
    public ResponseEntity<Optional<UsersResponseDTO>> getUser(@PathVariable Long id) {
        try {
            Optional<UsersResponseDTO> response = usersService.getUser(id);

            // Si el servicio devuelve un Optional vacío, aquí podrías manejar un 404 manual
            // Por ahora, devuelve lo que encuentre con código 302.
            return ResponseEntity.status(HttpStatus.FOUND).body(response);
        } catch (Exception e) {
            // Captura errores inesperados y responde con 404 Not Found
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
    }

    @PostMapping
    public ResponseEntity <UsersResponseDTO> createUser(@RequestBody UsersRequestDTO userRequestDTO) {
        try {
            UsersResponseDTO response = usersService.createUser(userRequestDTO);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
        }
        
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        try {
            usersService.deleteUser(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();  
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
   
    }

    @PatchMapping("/{id}")
    public ResponseEntity<UsersResponseDTO> update(@PathVariable Long id, @RequestBody UsersRequestDTO userRequestDTO){
        try {
            UsersResponseDTO response = usersService.updateUser(id, userRequestDTO);
            return ResponseEntity.status(HttpStatus.OK).body(response);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
        }
    }






}
