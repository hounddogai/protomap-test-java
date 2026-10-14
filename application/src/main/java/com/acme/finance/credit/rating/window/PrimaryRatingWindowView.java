package com.acme.finance.credit.rating.window;

/** How screens and exports show a primary rating window. */
public record PrimaryRatingWindowView(
        String code,
        String name,
        String entityCode,
        String locale,
        String phone,
        String costCenterText,
        String quantityText,
        String statusLabel) {}
