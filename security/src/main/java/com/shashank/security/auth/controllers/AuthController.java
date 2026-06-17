package com.shashank.security.auth.controllers;

import com.shashank.security.auth.models.JwtUtil;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@AllArgsConstructor
@RestController
@RequestMapping("/auth")
public class AuthController {
    private final JwtUtil jwtUtil = new JwtUtil();

    @PostMapping("/login")
    public String login() {

        return jwtUtil.generateToken("shashank");
    }
}
