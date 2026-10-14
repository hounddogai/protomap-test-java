package com.acme.finance.credit.rating.batch;

/** How screens and exports show a rating preference. */
public record RatingPreferenceView(
        String code,
        String title,
        String attempts,
        String sequence,
        String ceilingText,
        String statusLabel) {}
