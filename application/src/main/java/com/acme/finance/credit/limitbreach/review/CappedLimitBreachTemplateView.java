package com.acme.finance.credit.limitbreach.review;

/** How screens and exports show a capped limit breach template. */
public record CappedLimitBreachTemplateView(
        String code,
        String label,
        String sourceText,
        String fxRate,
        String pinnedText,
        String summaryText,
        String valueDate,
        String statusLabel) {}
