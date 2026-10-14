package com.acme.finance.credit.covenant.tier;

/** How screens and exports show a rolling covenant threshold. */
public record RollingCovenantThresholdView(
        String codeText,
        String label,
        String titleText,
        String expiresAt,
        String batchSize,
        String statusLabel) {}
