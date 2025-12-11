package com.example.documents.service;

import com.example.documents.model.Document;
import com.example.documents.repository.DocumentRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class DocumentService {

    @Value("${file.upload-dir}")
    private String uploadDir;

    private final DocumentRepository repo;

    public DocumentService(DocumentRepository repo) {
        this.repo = repo;
    }

    public Document upload(MultipartFile file) throws IOException {

        if (!file.getContentType().equals("application/pdf")) {
            throw new RuntimeException("Only PDF files are allowed");
        }

        Files.createDirectories(Paths.get(uploadDir));

        String filename = System.currentTimeMillis() + "-" + file.getOriginalFilename();
        Path filepath = Paths.get(uploadDir, filename);

        Files.copy(file.getInputStream(), filepath, StandardCopyOption.REPLACE_EXISTING);

        Document doc = new Document(
                null,
                filename,
                filepath.toString(),
                file.getSize(),
                LocalDateTime.now()
        );

        return repo.save(doc);
    }

    public List<Document> listAll() {
        return repo.findAll();
    }

    public Document getById(Long id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("File not found"));
    }


    public byte[] download(Long id) throws IOException {
        Document doc = getById(id);
        return Files.readAllBytes(Path.of(doc.getFilepath()));
    }

    public void delete(Long id) throws IOException {
        Document doc = getById(id);
        Files.deleteIfExists(Path.of(doc.getFilepath()));
        repo.delete(doc);
    }
}
