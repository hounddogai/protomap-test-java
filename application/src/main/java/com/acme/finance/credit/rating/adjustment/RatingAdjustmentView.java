package com.acme.finance.credit.rating.adjustment;

/** How screens and exports show a rating adjustment. */
public record RatingAdjustmentView(
        String code,
        String name,
        String descriptionText,
        String rate,
        String retries,
        String score,
        String createdAtText,
        String ledgerCode,
        String notes,
        String statusLabel) {}
