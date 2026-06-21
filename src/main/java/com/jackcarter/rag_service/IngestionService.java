package com.jackcarter.rag_service;

import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import org.springframework.ai.reader.tika.TikaDocumentReader;
import org.springframework.ai.document.Document;

import java.util.List;

@Service
public class IngestionService {

    private final VectorStore vectorStore;

    public IngestionService(VectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }

    public void ingest(Resource resource, String filename) {
        TikaDocumentReader reader = new TikaDocumentReader(resource);
        List<Document> documents = reader.get();

        TokenTextSplitter splitter = TokenTextSplitter.builder().withChunkSize(800).build();
        List<Document> chunks = splitter.apply(documents);

        chunks.forEach(chunk -> chunk.getMetadata().put("filename", filename));

        vectorStore.add(chunks);
    }
}
