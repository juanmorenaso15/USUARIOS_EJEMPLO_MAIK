package com.mifichafavortia.usuarios.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


import org.springframework.stereotype.Service;

import com.mifichafavortia.usuarios.dto.UsersRequestDTO;
import com.mifichafavortia.usuarios.dto.UsersResponseDTO;
import com.mifichafavortia.usuarios.entity.Users;
import com.mifichafavortia.usuarios.repository.UsersRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UsersService {

    private final UsersRepository usersRepository;

    
    public UsersResponseDTO createUser(UsersRequestDTO usersRequestDTO){
        Users user = new Users();
        user.setName(usersRequestDTO.getName());
        user.setEmail(usersRequestDTO.getEmail());
        user.setAge(usersRequestDTO.getAge());

        usersRepository.save(user);
        UsersResponseDTO response = new UsersResponseDTO();
        response.setId(user.getId());
        response.setName(user.getName());
        response.setEmail(user.getEmail());
        response.setAge(user.getAge());

        return response;
    }

public Optional<UsersResponseDTO> getUser(Long id) {
        // Buscamos el usuario en el repositorio
        Optional<Users> optionalUser = usersRepository.findById(id);

        // Verificamos si el usuario existe antes de intentar mapearlo
        if (optionalUser.isPresent()) {
            Users user = optionalUser.get();
            UsersResponseDTO response = new UsersResponseDTO();

            // Mapeo de datos de la entidad encontrada al DTO
            response.setId(user.getId());
            response.setName(user.getName());
            response.setEmail(user.getEmail());
            response.setAge(user.getAge());

            return Optional.of(response);
        } else {
            // Si no existe, devolvemos un Optional vacío para que el Controller maneje el
            // 404
            return Optional.empty();
        }
    }

    public List<UsersResponseDTO> getUsers(){
        List<Users> users = usersRepository.findAll();
        List<UsersResponseDTO> listUsers = new ArrayList<>();

        for (Users user: users){
            UsersResponseDTO usersResponseDTO = new UsersResponseDTO();
            usersResponseDTO.setId(user.getId());
            usersResponseDTO.setName(user.getName());
            usersResponseDTO.setEmail(user.getEmail());
            usersResponseDTO.setAge(user.getAge());

            listUsers.add(usersResponseDTO);

        }
        return listUsers;
    }

    public void deleteUser(Long id){
        
        usersRepository.deleteById(id);
    }

    public UsersResponseDTO updateUser(Long id, UsersRequestDTO userRequestDTO) {
        Users users = usersRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado con ID: " + id));

                if (userRequestDTO.getName() != null) {
                    users.setName(userRequestDTO.getName());
                    
                }
                if (userRequestDTO.getEmail() != null) {
                    users.setEmail(userRequestDTO.getEmail());
                }
                if (userRequestDTO.getAge() != null) {
                    users.setAge(userRequestDTO.getAge());
                }
                usersRepository.save(users);
                UsersResponseDTO response = new UsersResponseDTO();
                response.setId(users.getId());
                response.setName(users.getName());
                response.setEmail(users.getEmail());
                response.setAge(users.getAge());

                
                return response;
    }


}
