package com.springai.reference.config;

import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.vectorstore.pgvector.PgVectorStore;
import org.springframework.jdbc.core.JdbcTemplate;

public class VectorStoreConfig {
    private final EmbeddingModel embeddingModel;

    public VectorStoreConfig(EmbeddingModel embeddingModel) {
        this.embeddingModel = embeddingModel;
    }

    public PgVectorStore pgVectorStore(JdbcTemplate jdbcTemplate) {
        return PgVectorStore.builder(jdbcTemplate, this.embeddingModel)
                .initializeSchema(true)
                .schemaName(PgVectorStore.DEFAULT_SCHEMA_NAME)
                .vectorTableName(PgVectorStore.DEFAULT_TABLE_NAME)
                .build();
    }
}
