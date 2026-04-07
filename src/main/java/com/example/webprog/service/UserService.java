package com.example.webprog.service;


import com.example.webprog.model.User;
import com.example.webprog.repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Service
public class UserService implements UserDetailsService {

    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository repository, PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    public void register(String username, String password) {
        String encodedPassword = passwordEncoder.encode(password);

        Set<String> roles = new HashSet<>();
        roles.add("ROLE_USER");

        repository.save(new User(username, encodedPassword, roles));
    }

    public void registerAdmin(String username, String password, boolean isAdmin) {
        String encodedPassword = passwordEncoder.encode(password);

        Set<String> roles = new HashSet<>();
        if(isAdmin){
            roles.add("ROLE_ADMIN");
        }

        repository.save(new User(username, encodedPassword, roles));
    }


    @Override
    public UserDetails loadUserByUsername(String username) {
        User user = repository.findByUsername(username);
        if (user == null) {
            throw new UsernameNotFoundException("User not found");
        }

        return org.springframework.security.core.userdetails.User
                .withUsername(user.getUsername())
                .password(user.getPassword())
                .roles(user.getRoles().stream()
                        .map(r -> r.replace("ROLE_", ""))
                        .toArray(String[]::new))
                .build();
    }
}

