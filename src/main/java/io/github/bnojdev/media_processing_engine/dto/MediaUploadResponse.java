package io.github.bnojdev.media_processing_engine.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class MediaUploadResponse {

    private Long id;

    private String originalFileName;

    private String contentType;

    private Long fileSize;

    private String downloadUrl;
}
