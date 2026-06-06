package org.example.ex_03.controller;

import org.example.ex_03.model.dto.LogoutRequest;
import org.example.ex_03.security.CustomUserDetails;
import org.example.ex_03.service.RefreshTokenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private RefreshTokenService refreshTokenService;

    @PostMapping("/logout")
    public String logout(
            Authentication authentication,
            @RequestBody LogoutRequest request
    ) {

        Long userId =
                ((CustomUserDetails)
                        authentication.getPrincipal())
                        .getId();

        refreshTokenService.logoutCurrentDevice(
                userId,
                request.getDeviceId()
        );

        return "Logout current device success";
    }

    @PostMapping("/logoutAllDevices")
    public String logoutAllDevices(
            Authentication authentication
    ) {

        Long userId =
                ((CustomUserDetails)
                        authentication.getPrincipal())
                        .getId();

        refreshTokenService.logoutAllDevices(
                userId
        );

        return "Logout all devices success";
    }
}