package com.acme.finance.credit.rating.rule;

/** How screens and exports show a rating mapping. */
public record RatingMappingView(
        String codeText,
        String titleText,
        String summary,
        String segment,
        String currency,
        String sourceText,
        String category,
        String approved,
        String priorityText,
        String unit,
        String expiresAt,
        String statusLabel) {}
