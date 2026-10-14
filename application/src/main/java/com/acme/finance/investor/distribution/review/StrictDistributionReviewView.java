package com.acme.finance.investor.distribution.review;

/** How screens and exports show a strict distribution review. */
public record StrictDistributionReviewView(
        String codeText,
        String label,
        String version,
        String valueDate,
        String checksum,
        String contactEmail,
        String statusLabel) {}
