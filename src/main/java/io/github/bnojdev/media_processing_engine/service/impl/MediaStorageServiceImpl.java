package io.github.bnojdev.media_processing_engine.service.impl;

import io.github.bnojdev.media_processing_engine.dto.MediaUploadResponse;
import io.github.bnojdev.media_processing_engine.entity.MediaFile;
import io.github.bnojdev.media_processing_engine.repository.MediaFileRepository;
import io.github.bnojdev.media_processing_engine.service.MediaStorageService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class MediaStorageServiceImpl implements MediaStorageService {

    private final MediaFileRepository mediaFileRepository;

    @Value("${mediaflow.storage.location}")
    private String uploadDir;

    @Override
    public MediaUploadResponse upload(MultipartFile file) {

        try {

            String storedFileName =
                    UUID.randomUUID() + "_" + file.getOriginalFilename();

            Path uploadPath = Paths.get(uploadDir);

            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            Path filePath = uploadPath.resolve(storedFileName);

            Files.copy(file.getInputStream(), filePath);

            MediaFile mediaFile = new MediaFile();

            mediaFile.setOriginalFileName(file.getOriginalFilename());
            mediaFile.setStoredFileName(storedFileName);
            mediaFile.setContentType(file.getContentType());
            mediaFile.setFileSize(file.getSize());
            mediaFile.setFilePath(filePath.toString());
            mediaFile.setUploadedAt(LocalDateTime.now());

            MediaFile saved = mediaFileRepository.save(mediaFile);

            return MediaUploadResponse.builder()
                    .id(saved.getId())
                    .originalFileName(saved.getOriginalFileName())
                    .contentType(saved.getContentType())
                    .fileSize(saved.getFileSize())
                    .downloadUrl("/api/media/" + saved.getId())
                    .build();

        } catch (IOException e) {
            throw new RuntimeException("File upload failed");
        }
    }
}