package com.shashank.security.users.repositories;

import com.shashank.security.users.models.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<User,Long> {
}
