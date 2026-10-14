package com.acme.finance.closeops.periodclose.estimate;

/** How screens and exports show a period close estimate. */
public record PeriodCloseEstimateView(
        String codeText,
        String titleText,
        String discount,
        String ownerId,
        String windowDays,
        String ledgerCodeText,
        String contactEmail,
        String durationMinutesText,
        String statusLabel) {}
