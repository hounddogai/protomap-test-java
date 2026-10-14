package com.acme.finance.leasing.renewal.draft;

/** How screens and exports show a renewal target. */
public record RenewalTargetView(
        String code,
        String title,
        String interestRateText,
        String expiresAt,
        String summaryText,
        String sequence,
        String weight,
        String windowDays,
        String notes,
        String priorityText,
        String statusLabel) {}
