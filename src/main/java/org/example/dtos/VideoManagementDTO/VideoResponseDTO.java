package org.example.dtos.VideoManagementDTO;

import org.example.constants.VideoVisibility;

import java.time.Instant;

public record VideoResponseDTO(
        Long Id,
        String title,
        String video_url,
        String thumbnail_url,
        VideoVisibility visibility,
        Long viewCount,
        Instant createdAt
) {
}
