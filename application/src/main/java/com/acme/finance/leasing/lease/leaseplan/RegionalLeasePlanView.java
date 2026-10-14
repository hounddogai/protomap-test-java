package com.acme.finance.leasing.lease.leaseplan;

/** How screens and exports show a regional lease plan. */
public record RegionalLeasePlanView(
        String code,
        String label,
        String valueDate,
        String rate,
        String revisionText,
        String expiresAt,
        String endsAt,
        String maximumText,
        String statusLabel) {}
