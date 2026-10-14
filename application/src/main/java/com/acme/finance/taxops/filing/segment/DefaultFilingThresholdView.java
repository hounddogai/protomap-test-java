package com.acme.finance.taxops.filing.segment;

/** How screens and exports show a default filing threshold. */
public record DefaultFilingThresholdView(
        String code,
        String title,
        String sequence,
        String interestRate,
        String counterparty,
        String principal,
        String region,
        String reviewerText,
        String categoryText,
        String createdAtText,
        String startsAt,
        String statusLabel) {}
