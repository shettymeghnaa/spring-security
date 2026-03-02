package org.hartford.jpa_security.controller;

import org.hartford.jpa_security.entity.MyUser;
import org.hartford.jpa_security.repository.UserRepo;
import org.hartford.jpa_security.utility.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
public class AuthController {
    @Autowired
    private AuthenticationManager authManager;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private PasswordEncoder encoder;

    @PostMapping("/register")
    public MyUser register(@RequestBody MyUser user) {
        user.setPassword(encoder.encode(user.getPassword()));
        return userRepo.save(user);
    }

    @PostMapping("/login")
    public JwtResponse login(@RequestBody JwtRequest jwtRequest) {
        String username = jwtRequest.getUsername();
        String password = jwtRequest.getPassword();
        UsernamePasswordAuthenticationToken t = new UsernamePasswordAuthenticationToken(username, password);
        authManager.authenticate(t);

        return  new JwtResponse(jwtUtil.generateToken(username));
    }

    @GetMapping("/hello")
    public String hello() {
        return "Hello Secured API";
    }
//    private final UserRepo userRepo;
//    private final PasswordEncoder encoder;
//
//    public AuthController(UserRepo userRepo, PasswordEncoder encoder) {
//        this.userRepo = userRepo;
//        this.encoder = encoder;
//    }
//
//    @PostMapping
//    public MyUser register(@RequestBody MyUser user) {
//        user.setPassword(encoder.encode(user.getPassword()));
//        return userRepo.save(user);
//    }
}
