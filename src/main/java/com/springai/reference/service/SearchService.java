package com.springai.reference.service;

import java.io.IOException;
import java.nio.file.Files;
import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.core.io.Resource;

@Service
public class SearchService {
    private static final Logger log = LoggerFactory.getLogger(SearchService.class);
    
    private final VectorStore vectorStore;

    @Value("classpath:docs/products-100.csv")
    private Resource resource;

    public SearchService(VectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }

    public void loadDocuments() {
        log.info("Document loading started.");

        try {
            List<Document> documents = Files.lines(resource.getFile().toPath())
                .map(Document::new)
                .collect(Collectors.toList());

            vectorStore.add(documents);

        } catch (IOException e) {
            throw new RuntimeException("Failed to read documents", e);
        }

        log.info("Document loading completed.");
    }

    public List<Document> search(String query) {
        log.info("Search started for query: {}", query);

        SearchRequest searchRequest = SearchRequest.builder()
            .query(query)
            .topK(5)
            .build();

        List<Document> results = vectorStore.similaritySearch(searchRequest);

        log.info("Search completed. Found {} results.", results.size());

        return results;
    }

}
