package com.acme.finance.revrec.standaloneprice.bundle;

/** How screens and exports show a standalone price segment. */
public record StandalonePriceSegmentView(
        String code,
        String nameText,
        String summary,
        String interestRate,
        String startsAt,
        String discount,
        String active,
        String budget,
        String description,
        String fxRateText,
        String statusLabel) {}
