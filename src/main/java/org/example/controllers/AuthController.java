package org.example.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.dtos.AuthenticationDTO.LoginRequestDTO;
import org.example.dtos.AuthenticationDTO.LoginResponseDTO;
import org.example.dtos.AuthenticationDTO.SignupRequestDTO;
import org.example.dtos.AuthenticationDTO.SignupResponseDTO;
import org.example.services.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping("/signup")
    public ResponseEntity<SignupResponseDTO> signup(
         @Valid @RequestBody SignupRequestDTO request
    ){
        SignupResponseDTO res = authService.signup(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(res);
    }

    // Takes refresh token and returns new access token
    @PostMapping("/refresh")
    public ResponseEntity<String> refreshToken(@Valid @RequestBody String refreshToken){
        String newAccessToken = authService.refreshAccessToken(refreshToken);
        return ResponseEntity.ok(" Access Token "+newAccessToken);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@Valid @RequestBody LoginRequestDTO request){
        LoginResponseDTO res = authService.login(request);
        return ResponseEntity.ok(res);
    }

}
