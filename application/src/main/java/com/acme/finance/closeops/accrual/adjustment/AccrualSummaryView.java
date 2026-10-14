package com.acme.finance.closeops.accrual.adjustment;

/** How screens and exports show a accrual summary. */
public record AccrualSummaryView(
        String code,
        String name,
        String sequence,
        String ownerId,
        String tenorDaysText,
        String phoneText,
        String ratioText,
        String rate,
        String country,
        String statusLabel) {}
