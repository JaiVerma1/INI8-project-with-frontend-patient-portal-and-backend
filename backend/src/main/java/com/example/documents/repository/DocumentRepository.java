package com.example.documents.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.documents.model.Document;

public interface DocumentRepository extends JpaRepository<Document, Long> {
}
