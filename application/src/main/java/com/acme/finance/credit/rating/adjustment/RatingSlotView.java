package com.acme.finance.credit.rating.adjustment;

/** How screens and exports show a rating slot. */
public record RatingSlotView(
        String codeText,
        String name,
        String threshold,
        String revision,
        String score,
        String taxRate,
        String discountText,
        String weightText,
        String versionText,
        String createdAt,
        String statusLabel) {}
