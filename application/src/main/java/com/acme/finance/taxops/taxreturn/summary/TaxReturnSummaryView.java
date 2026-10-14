package com.acme.finance.taxops.taxreturn.summary;

/** How screens and exports show a tax return summary. */
public record TaxReturnSummaryView(
        String code,
        String label,
        String budget,
        String durationMinutes,
        String expiresAt,
        String limit,
        String title,
        String statusLabel) {}
