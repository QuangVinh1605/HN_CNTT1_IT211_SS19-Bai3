package org.example.ex_03.repository;

import org.example.ex_03.model.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository
        extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
}
