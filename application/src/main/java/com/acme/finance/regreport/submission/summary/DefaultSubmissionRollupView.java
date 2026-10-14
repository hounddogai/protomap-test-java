package com.acme.finance.regreport.submission.summary;

/** How screens and exports show a default submission rollup. */
public record DefaultSubmissionRollupView(
        String code,
        String labelText,
        String counterparty,
        String durationMinutesText,
        String margin,
        String interestRate,
        String startsAt,
        String floorValue,
        String statusLabel) {}
