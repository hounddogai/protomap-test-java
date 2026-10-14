package com.acme.finance.taxops.filing.audit;

/** How screens and exports show a filing window. */
public record FilingWindowView(
        String code,
        String label,
        String interestRate,
        String name,
        String titleText,
        String fiscalPeriod,
        String ownerId,
        String endsAt,
        String rate,
        String floorValue,
        String statusLabel) {}
