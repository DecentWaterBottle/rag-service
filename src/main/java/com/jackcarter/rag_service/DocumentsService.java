package com.jackcarter.rag_service;

import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DocumentsService {

    private final JdbcTemplate jdbcTemplate;
    private final VectorStore vectorStore;

    public DocumentsService(JdbcTemplate jdbcTemplate, VectorStore vectorStore) {
        this.jdbcTemplate = jdbcTemplate;
        this.vectorStore = vectorStore;
    }

    public List<String> listFilenames() {
        String sql = "SELECT DISTINCT metadata->>'filename' AS filename FROM vector_store WHERE metadata->>'filename' IS NOT NULL";
        return jdbcTemplate.queryForList(sql, String.class);
    }

    public void deleteByFilename(String filename) {
        vectorStore.delete("filename == '" + filename + "'");
    }
}
