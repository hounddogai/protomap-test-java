package com.acme.finance.closeops.accrual.accrualledger;

/** How screens and exports show a seasonal accrual assignment. */
public record SeasonalAccrualAssignmentView(
        String code,
        String title,
        String exposureText,
        String contactEmailText,
        String budget,
        String bookingDateText,
        String durationMinutesText,
        String statusLabel) {}
