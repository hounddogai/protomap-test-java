package com.acme.finance.leasing.lease.threshold;

/** How screens and exports show a lease score. */
public record LeaseScoreView(
        String code,
        String name,
        String updatedAtText,
        String ledgerCode,
        String tenorDays,
        String region,
        String statusLabel) {}
