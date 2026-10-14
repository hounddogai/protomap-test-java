package com.acme.finance.credit.rating.seasonalratingwindow;

/** How screens and exports show a weighted rating batch. */
public record WeightedRatingBatchView(
        String code,
        String name,
        String currencyText,
        String title,
        String tenorDays,
        String contactEmail,
        String updatedAt,
        String externalRefText,
        String maximum,
        String minimum,
        String statusLabel) {}
