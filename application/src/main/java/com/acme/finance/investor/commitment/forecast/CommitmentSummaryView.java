package com.acme.finance.investor.commitment.forecast;

/** How screens and exports show a commitment summary. */
public record CommitmentSummaryView(
        String code,
        String title,
        String minimumText,
        String margin,
        String locale,
        String taxRateText,
        String entityCode,
        String statusLabel) {}
