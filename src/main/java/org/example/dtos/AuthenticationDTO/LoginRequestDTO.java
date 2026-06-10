package org.example.dtos.AuthenticationDTO;

public record LoginRequestDTO(
        String email,
        String password
) {
}
