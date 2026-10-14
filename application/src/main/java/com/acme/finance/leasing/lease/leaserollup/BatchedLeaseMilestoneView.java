package com.acme.finance.leasing.lease.leaserollup;

/** How screens and exports show a batched lease milestone. */
public record BatchedLeaseMilestoneView(
        String codeText,
        String title,
        String rate,
        String countryText,
        String localeText,
        String updatedAt,
        String name,
        String version,
        String floorValue,
        String statusLabel) {}
