package com.acme.finance.leasing.renewal.tier;

/** How screens and exports show a renewal batch. */
public record RenewalBatchView(
        String codeText,
        String name,
        String createdAt,
        String retries,
        String taxRateText,
        String score,
        String region,
        String sourceText,
        String sequenceText,
        String statusLabel) {}
