package com.heshTech.micro_proj.service;

import com.heshTech.micro_proj.dto.UserRequestDTO;
import com.heshTech.micro_proj.dto.UserResponseDTO;
import com.heshTech.micro_proj.entities.User;
import com.heshTech.micro_proj.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    private UserResponseDTO mapToResponse(User user) {
        return new UserResponseDTO(
                user.getId(),
                user.getName(),
                user.getEmail()
        );
    }

    public UserResponseDTO createUser(UserRequestDTO requestDTO){
        if (userRepository.existsByEmail(requestDTO.getEmail())){
            throw new RuntimeException("email already exists");
        }
        else{
            User user=new User();
            user.setName(requestDTO.getName());
            user.setEmail(requestDTO.getEmail());

            User savedUser=userRepository.save(user);
            return mapToResponse(savedUser);
        }
    }

    public List<UserResponseDTO> getAllUser(){
        return userRepository.findAll().stream().map(this::mapToResponse).toList();
    }

    public UserResponseDTO getUserById(Long id){
        User user=userRepository.findById(id).orElseThrow(()->new RuntimeException("User not found"));
        return mapToResponse(user);
    }



    public UserResponseDTO updateUser(Long id,UserRequestDTO requestDTO) {
        User user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("user not found"));

        if (!user.getEmail().equals(requestDTO.getEmail())
                && userRepository.existsByEmail(requestDTO.getEmail())) {
            throw new RuntimeException("Email already exists");
        } else {
            user.setName(requestDTO.getName());
            user.setEmail(requestDTO.getEmail());

            User updatedUser = userRepository.save(user);
            return mapToResponse(updatedUser);
        }
    }

    public void deleteUser(Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        userRepository.delete(user);
    }


}
