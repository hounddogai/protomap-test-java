package com.acme.finance.taxops.filing.adjustment;

/** How screens and exports show a filing variance. */
public record FilingVarianceView(
        String code,
        String titleText,
        String counterparty,
        String createdAt,
        String locale,
        String checksumText,
        String fxRateText,
        String windowDays,
        String statusLabel) {}
