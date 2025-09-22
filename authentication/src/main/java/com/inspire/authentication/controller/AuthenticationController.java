package com.inspire.authentication.controller;

import com.inspire.authentication.dto.UserDto;
import com.inspire.authentication.model.User;
import com.inspire.authentication.response.LoginResponse;
import com.inspire.authentication.service.AuthenticationService;
import com.inspire.authentication.service.JWTService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthenticationController {

    private final JWTService jwtService;
    private final AuthenticationService authenticationService;


    public AuthenticationController(JWTService jwtService, AuthenticationService authenticationService) {
        this.jwtService = jwtService;
        this.authenticationService = authenticationService;
    }

    @PostMapping("/signup")
    public ResponseEntity<User> register(@RequestBody UserDto userDto) {
        return ResponseEntity.ok(authenticationService.signup(userDto));
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> signin(@RequestBody UserDto userDto) {
        String jwtToken = jwtService.generateToken(authenticationService.signin(userDto));
        LoginResponse loginResponse = new LoginResponse(jwtToken, jwtService.getExpirationTime());
        return ResponseEntity.ok(loginResponse);
    }
}
