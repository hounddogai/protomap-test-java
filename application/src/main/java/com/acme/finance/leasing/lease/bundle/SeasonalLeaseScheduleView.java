package com.acme.finance.leasing.lease.bundle;

/** How screens and exports show a seasonal lease schedule. */
public record SeasonalLeaseScheduleView(
        String code,
        String label,
        String rate,
        String reviewerText,
        String approvedText,
        String retries,
        String graceDays,
        String counterpartyText,
        String principalText,
        String statusLabel) {}
