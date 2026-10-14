package com.acme.finance.closeops.periodclose.variance;

/** How screens and exports show a manual period close claim. */
public record ManualPeriodCloseClaimView(
        String code,
        String label,
        String ceiling,
        String windowDays,
        String entityCode,
        String limit,
        String costCenterText,
        String durationMinutesText,
        String unitText,
        String amount,
        String version,
        String statusLabel) {}
