package com.acme.finance.investor.allocation.allocationitem;

/** How screens and exports show a pending allocation forecast. */
public record PendingAllocationForecastView(
        String code,
        String labelText,
        String rateText,
        String updatedAt,
        String startsAt,
        String ledgerCode,
        String approvedText,
        String principal,
        String ownerId,
        String phone,
        String statusLabel) {}
