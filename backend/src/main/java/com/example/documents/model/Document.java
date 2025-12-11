package com.example.documents.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Document {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String filename;

    private String filepath;

    private Long filesize;

    private LocalDateTime createdAt;


    public Document() {
    }

    public Document(Long id, String filename, String filepath, Long filesize, LocalDateTime createdAt) {
        this.id = id;
        this.filename = filename;
        this.filepath = filepath;
        this.filesize = filesize;
        this.createdAt = createdAt;
    }

    public Document(String filename, String filepath, Long filesize, LocalDateTime createdAt) {
        this.filename = filename;
        this.filepath = filepath;
        this.filesize = filesize;
        this.createdAt = createdAt;
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFilename() {
        return filename;
    }

    public void setFilename(String filename) {
        this.filename = filename;
    }

    public String getFilepath() {
        return filepath;
    }

    public void setFilepath(String filepath) {
        this.filepath = filepath;
    }

    public Long getFilesize() {
        return filesize;
    }

    public void setFilesize(Long filesize) {
        this.filesize = filesize;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }


    @Override
    public String toString() {
        return "Document{" +
                "id=" + id +
                ", filename='" + filename + '\'' +
                ", filepath='" + filepath + '\'' +
                ", filesize=" + filesize +
                ", createdAt=" + createdAt +
                '}';
    }
}
