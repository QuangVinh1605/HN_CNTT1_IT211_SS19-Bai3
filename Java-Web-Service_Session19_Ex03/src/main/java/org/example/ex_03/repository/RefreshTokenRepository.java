package org.example.ex_03.repository;


import org.example.ex_03.model.entity.RefreshToken;
import org.example.ex_03.model.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.Instant;
import java.util.Optional;

public interface RefreshTokenRepository
        extends JpaRepository<RefreshToken, Long> {

    Optional<RefreshToken> findByToken(String token);

    void deleteByToken(String token);

    void deleteByUser(User user);

    void deleteByUserAndDeviceId(User user, String deviceId);

    long deleteByExpiryDateBefore(Instant now);
}
