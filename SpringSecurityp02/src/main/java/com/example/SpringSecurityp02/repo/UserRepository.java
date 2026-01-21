package com.example.SpringSecurityp02.repo;

import com.example.SpringSecurityp02.Entity.User;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByName(String username);
}
