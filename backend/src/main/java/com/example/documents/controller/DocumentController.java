package com.example.documents.controller;

import com.example.documents.model.Document;
import com.example.documents.service.DocumentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/documents")   // ✅ matches frontend
@CrossOrigin(origins = "http://localhost:3000") // CRA React port
public class DocumentController {

    @Autowired
    private DocumentService service;

    @PostMapping("/upload")
    public ResponseEntity<Document> uploadFile(@RequestParam("file") MultipartFile file) throws Exception {
        Document saved = service.upload(file);
        return ResponseEntity.ok(saved);
    }

    @GetMapping
    public List<Document> listAll() {
        return service.listAll();
    }

    @GetMapping("/download/{id}")
    public ResponseEntity<ByteArrayResource> download(@PathVariable Long id) throws Exception {

        Document doc = service.getById(id);
        byte[] data = service.download(id);

        ByteArrayResource resource = new ByteArrayResource(data);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"" + doc.getFilename() + "\"")
                .contentType(MediaType.APPLICATION_PDF)
                .contentLength(data.length)
                .body(resource);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) throws Exception {
        service.delete(id);
        return ResponseEntity.ok("File deleted successfully.");
    }
}
