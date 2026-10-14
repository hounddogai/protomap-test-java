package com.acme.finance.leasing.lease.leasepreference;

/** How screens and exports show a lease policy. */
public record LeasePolicyView(
        String codeText,
        String name,
        String tenorDays,
        String contactEmail,
        String marginText,
        String ownerId,
        String discount,
        String rate,
        String fxRateText,
        String timezone,
        String statusLabel) {}
