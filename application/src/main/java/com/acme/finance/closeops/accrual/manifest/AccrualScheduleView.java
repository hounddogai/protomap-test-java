package com.acme.finance.closeops.accrual.manifest;

/** How screens and exports show a accrual schedule. */
public record AccrualScheduleView(
        String codeText,
        String title,
        String notes,
        String interestRateText,
        String attempts,
        String statusLabel) {}
