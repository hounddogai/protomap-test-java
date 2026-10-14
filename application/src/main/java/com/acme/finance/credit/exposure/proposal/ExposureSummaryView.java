package com.acme.finance.credit.exposure.proposal;

/** How screens and exports show a exposure summary. */
public record ExposureSummaryView(
        String code,
        String label,
        String createdAt,
        String contactEmailText,
        String channel,
        String statusLabel) {}
