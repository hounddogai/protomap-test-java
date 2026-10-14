package com.acme.finance.credit.rating.budget;

/** How screens and exports show a rating budget. */
public record RatingBudgetView(
        String code,
        String title,
        String expiresAt,
        String interestRateText,
        String fxRate,
        String regionText,
        String description,
        String name,
        String contactEmail,
        String minimumText,
        String statusLabel) {}
