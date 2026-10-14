package com.acme.finance.credit.rating.group;

/** How screens and exports show a rating summary. */
public record RatingSummaryView(
        String code,
        String label,
        String glAccountText,
        String name,
        String maximum,
        String fiscalPeriod,
        String segment,
        String costCenter,
        String statusLabel) {}
