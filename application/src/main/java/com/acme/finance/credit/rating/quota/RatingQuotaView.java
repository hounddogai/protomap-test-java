package com.acme.finance.credit.rating.quota;

/** How screens and exports show a rating quota. */
public record RatingQuotaView(
        String code,
        String titleText,
        String priority,
        String glAccount,
        String fxRateText,
        String statusLabel) {}
