package com.example.service;

import com.example.dto.UserDTO;
import com.example.entity.Address;
import com.example.entity.User;
import com.example.exception.ResourceNotFoundException;
import com.example.mapper.UserMapper;
import com.example.repository.UserRepository;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

    @Service
    @RequiredArgsConstructor
    public class UserService {

        private final UserRepository repo;
        private final UserMapper mapper;

        public UserDTO create(UserDTO dto) {
            User user = mapper.toEntity(dto);
            return mapper.toDTO(repo.save(user));
        }

        public List<UserDTO> getAll() {
            return repo.findAll()
                    .stream()
                    .map(mapper::toDTO)
                    .toList();
        }

        public UserDTO getById(Long id) {
            return mapper.toDTO(repo.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("User not found")));
        }

        public UserDTO update(Long id, UserDTO dto) {
            User user = repo.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("User not found"));

            user.setName(dto.name());
            user.setEmail(dto.email());
            user.setAddress(new Address(
                    dto.street(), dto.city(), dto.state(), dto.zipCode()
            ));

            return mapper.toDTO(repo.save(user));
        }

        public void delete(Long id) {
            repo.deleteById(id);
        }
    }


