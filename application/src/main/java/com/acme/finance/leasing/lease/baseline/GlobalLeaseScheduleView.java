package com.acme.finance.leasing.lease.baseline;

/** How screens and exports show a global lease schedule. */
public record GlobalLeaseScheduleView(
        String code,
        String labelText,
        String amount,
        String fxRateText,
        String approved,
        String contactEmail,
        String budgetText,
        String currency,
        String statusLabel) {}
