package com.shashank.security.users.controllers;


import com.shashank.security.users.services.UserServices;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
@RequestMapping("User")
@NoArgsConstructor
public class UserController {
    private UserServices userServices;

}
