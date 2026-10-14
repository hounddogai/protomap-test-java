package com.acme.finance.taxops.nexus.bundle;

/** How screens and exports show a nexus cycle. */
public record NexusCycleView(
        String codeText,
        String name,
        String currency,
        String entityCode,
        String contactEmailText,
        String batchSize,
        String rate,
        String statusLabel) {}
