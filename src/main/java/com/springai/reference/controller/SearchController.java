package com.springai.reference.controller;

import org.springframework.web.bind.annotation.RestController;
import com.springai.reference.service.SearchService;

import jakarta.validation.constraints.NotNull;

import java.util.List;
import org.springframework.ai.document.Document;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class SearchController {

    private final SearchService searchService;

    public SearchController(SearchService searchService) {
        this.searchService = searchService;
    }
    
    @PostMapping("/load")
    public String loadDocuments() {
        searchService.loadDocuments();
        return "Document Loaded";
    }

    @GetMapping("/search")
    public List<String> search(@RequestParam("query") @NotNull String query) {
        List<Document> results = searchService.search(query);

        List<String> contents = results.stream()
            .map(Document::getText)
            .toList();

        return contents;
    }
    
}
