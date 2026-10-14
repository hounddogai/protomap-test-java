package com.acme.finance.investor.distribution.assignment;

/** How screens and exports show a distribution template. */
public record DistributionTemplateView(
        String code,
        String label,
        String discount,
        String graceDays,
        String pinnedText,
        String summary,
        String categoryText,
        String ownerId,
        String ledgerCodeText,
        String cost,
        String interestRate,
        String statusLabel) {}
