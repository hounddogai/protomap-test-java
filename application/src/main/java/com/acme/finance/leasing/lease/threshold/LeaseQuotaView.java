package com.acme.finance.leasing.lease.threshold;

/** How screens and exports show a lease quota. */
public record LeaseQuotaView(
        String code,
        String labelText,
        String region,
        String category,
        String score,
        String statusLabel) {}
