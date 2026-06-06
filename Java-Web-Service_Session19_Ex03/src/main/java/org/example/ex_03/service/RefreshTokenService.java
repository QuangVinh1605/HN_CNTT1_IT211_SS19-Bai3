package org.example.ex_03.service;

import jakarta.transaction.Transactional;
import org.example.ex_03.model.entity.RefreshToken;
import org.example.ex_03.model.entity.User;
import org.example.ex_03.repository.RefreshTokenRepository;
import org.example.ex_03.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.UUID;

@Service
public class RefreshTokenService {

    @Autowired
    private RefreshTokenRepository refreshTokenRepository;

    @Autowired
    private UserRepository userRepository;

    public RefreshToken createRefreshToken(
            Long userId,
            String deviceId
    ) {

        User user = userRepository.findById(userId)
                .orElseThrow();

        RefreshToken token = new RefreshToken();

        token.setUser(user);

        token.setToken(
                UUID.randomUUID().toString()
        );

        token.setDeviceId(deviceId);

        token.setExpiryDate(
                Instant.now()
                        .plus(7, ChronoUnit.DAYS)
        );

        return refreshTokenRepository.save(token);
    }

    public RefreshToken verifyExpiration(
            RefreshToken token
    ) {

        if (token.getExpiryDate()
                .isBefore(Instant.now())) {

            refreshTokenRepository.delete(token);

            throw new RuntimeException(
                    "Refresh token expired"
            );
        }

        return token;
    }

    @Transactional
    public void logoutCurrentDevice(
            Long userId,
            String deviceId
    ) {

        User user = userRepository.findById(userId)
                .orElseThrow();

        refreshTokenRepository
                .deleteByUserAndDeviceId(
                        user,
                        deviceId
                );
    }

    @Transactional
    public void logoutAllDevices(
            Long userId
    ) {

        User user = userRepository.findById(userId)
                .orElseThrow();

        refreshTokenRepository
                .deleteByUser(user);
    }

    public long cleanupExpiredTokens() {

        return refreshTokenRepository
                .deleteByExpiryDateBefore(
                        Instant.now()
                );
    }
}