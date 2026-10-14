package com.acme.finance.investor.distribution.batch;

/** How screens and exports show a regional distribution manifest. */
public record RegionalDistributionManifestView(
        String codeText,
        String title,
        String revision,
        String batchSize,
        String sequence,
        String name,
        String updatedAt,
        String visible,
        String category,
        String interestRate,
        String statusLabel) {}
