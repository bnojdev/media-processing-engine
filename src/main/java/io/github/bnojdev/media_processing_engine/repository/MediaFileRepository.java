package io.github.bnojdev.media_processing_engine.repository;

import io.github.bnojdev.media_processing_engine.entity.MediaFile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MediaFileRepository extends JpaRepository<MediaFile, Long> {
}