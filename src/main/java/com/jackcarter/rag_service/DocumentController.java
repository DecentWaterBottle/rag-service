package com.jackcarter.rag_service;

import org.springframework.core.io.InputStreamResource;
import org.springframework.core.io.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
public class DocumentController {

    private final IngestionService ingestionService;
    private final DocumentsService documentsService;

    public DocumentController(IngestionService ingestionService, DocumentsService documentsService) {
        this.ingestionService = ingestionService;
        this.documentsService = documentsService;
    }

    @PostMapping("/documents/upload")
    @CrossOrigin(origins = "http://localhost:63342")
    public ResponseEntity<String> receiveFile(@RequestParam("file") MultipartFile file) throws IOException {
        Resource resource = new InputStreamResource(file.getInputStream());
        ingestionService.ingest(resource, file.getOriginalFilename());
        return ResponseEntity.ok("Uploaded: " + file.getOriginalFilename());
    }

    @GetMapping("/documents/get-all-files")
    @CrossOrigin(origins = "http://localhost:63342")
    public ResponseEntity<List<String>> getAllFiles() {
        List<String> filenames = documentsService.listFilenames();
        return ResponseEntity.ok(filenames);
    }

    @DeleteMapping("/documents/delete/{filename}")
    @CrossOrigin(origins = "http://localhost:63342")
    public ResponseEntity<String> deleteFile(@PathVariable String filename) {
        documentsService.deleteByFilename(filename);
        return ResponseEntity.ok("Deleted: " + filename);
    }

}
