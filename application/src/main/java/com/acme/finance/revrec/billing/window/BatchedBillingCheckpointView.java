package com.acme.finance.revrec.billing.window;

/** How screens and exports show a batched billing checkpoint. */
public record BatchedBillingCheckpointView(
        String code,
        String name,
        String attempts,
        String batchSize,
        String scoreText,
        String cost,
        String locale,
        String contactEmailText,
        String notes,
        String statusLabel) {}
