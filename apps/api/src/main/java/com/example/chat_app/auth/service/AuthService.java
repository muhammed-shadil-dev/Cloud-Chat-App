package com.example.chat_app.auth.service;

import com.example.chat_app.auth.dto.LoginRequest;
import com.example.chat_app.auth.dto.RegisterRequest;
import com.example.chat_app.auth.dto.RegisterResponse;
import com.example.chat_app.users.entity.User;
import com.example.chat_app.users.service.UserRegistrationService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import com.example.chat_app.auth.dto.LoginResponse;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.*;


@Service //Create one object of this class and manage it.
public class AuthService {

    private final UserRegistrationService userRegistrationService;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtEncoder jwtEncoder;

    public AuthService(UserRegistrationService userRegistrationService, PasswordEncoder passwordEncoder,
                       AuthenticationManager authenticationManager,JwtEncoder jwtEncoder) {
        this.userRegistrationService = userRegistrationService;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtEncoder = jwtEncoder;
    }

    public RegisterResponse register(RegisterRequest request) {
        String passwordHash = passwordEncoder.encode(request.getPassword());
        User savedUser = userRegistrationService.register(
                request.getUsername(),
                request.getEmail(),
                passwordHash
        );

        return RegisterResponse.builder()
                .id(savedUser.getId())
                .username(savedUser.getUsername())
                .email(savedUser.getEmail())
                .message("User registered successfully")
                .build();
    }

    public LoginResponse login(LoginRequest request) {
        var credentials = UsernamePasswordAuthenticationToken.unauthenticated(
                request.getUsernameOrEmail(),
                request.getPassword()
        );
        var authenticatedUser = authenticationManager.authenticate(credentials);
        Instant now = Instant.now();
        var claims = JwtClaimsSet.builder()
                .subject(authenticatedUser.getName())
                .issuedAt(now)
                .expiresAt(now.plus(15, ChronoUnit.MINUTES))
                .build();

        var header = JwsHeader.with(MacAlgorithm.HS256).build();
        String token = jwtEncoder.encode(
                JwtEncoderParameters.from(header, claims)
        ).getTokenValue();

        return LoginResponse.builder()
                .accessToken(token)
                .tokenType("Bearer")
                .build();
    }

}
