package io.github.bnojdev.media_processing_engine.service;


import io.github.bnojdev.media_processing_engine.dto.MediaUploadResponse;
import org.springframework.web.multipart.MultipartFile;

public interface MediaStorageService {

    MediaUploadResponse upload(MultipartFile file);
}