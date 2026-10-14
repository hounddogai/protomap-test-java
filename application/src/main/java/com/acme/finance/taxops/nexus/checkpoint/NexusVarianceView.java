package com.acme.finance.taxops.nexus.checkpoint;

/** How screens and exports show a nexus variance. */
public record NexusVarianceView(
        String codeText,
        String name,
        String batchSize,
        String title,
        String notes,
        String statusLabel) {}
