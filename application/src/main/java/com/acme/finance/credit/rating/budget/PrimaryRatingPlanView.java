package com.acme.finance.credit.rating.budget;

/** How screens and exports show a primary rating plan. */
public record PrimaryRatingPlanView(
        String codeText,
        String labelText,
        String versionText,
        String costText,
        String interestRateText,
        String glAccount,
        String timezone,
        String category,
        String region,
        String statusLabel) {}
