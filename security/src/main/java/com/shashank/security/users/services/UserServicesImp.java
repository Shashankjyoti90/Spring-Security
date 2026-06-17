package com.shashank.security.users.services;

import com.shashank.security.users.repositories.UserRepo;
import org.springframework.stereotype.Service;

@Service
public class UserServicesImp implements UserServices {
    private UserRepo userRepo;
}
