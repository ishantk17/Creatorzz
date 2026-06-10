package org.example.services;

import lombok.RequiredArgsConstructor;
import org.example.Exception.AuthException;
import org.example.dtos.VideoManagementDTO.UploadRequestDTO;
import org.example.dtos.VideoManagementDTO.UploadResponseDTO;
import org.example.entities.User;
import org.example.entities.Video;
import org.example.repositories.UserRepository;
import org.example.repositories.VideoRepository;
import org.example.services.validation.FileValidation;
import org.example.strategy.StorageStrategy;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class VideoManagementService {
    private final FileValidation fileValidation;
    private final StorageStrategy storage;

    private final VideoRepository videoRepository;
    private final UserRepository userRepository;

    public UploadResponseDTO upload(MultipartFile file , UploadRequestDTO metadata){
        // Validate File
        fileValidation.validate(file);

        /* Store File */
        // create storage key
        String storageKey = "videos/" + UUID.randomUUID() + "_" + file.getOriginalFilename();
        storage.store(file,storageKey);

        // connect user table to video table
        Authentication authenticatedUser = SecurityContextHolder.getContext().getAuthentication();
        Long userId = (Long)authenticatedUser.getPrincipal();
        User user = userRepository.findById(userId).orElseThrow(()-> new AuthException(HttpStatus.UNAUTHORIZED , "User not found "));

        //save metdata in DB
        Video video = new Video(metadata.title() , storageKey , metadata.visibility());
        video.setUser(user);

        Video savedVideo = videoRepository.save(video);
        return new UploadResponseDTO(
                savedVideo.getId(),
                savedVideo.getTitle(),
                storageKey,
                null, // thumbnail url can be generated later
                savedVideo.getVisibility()
        );
    }

    
}
