package org.example.dtos.AuthenticationDTO;

public record LoginResponseDTO(
        String accessToken,
        String refreshToken,
        String message
) {
}
