package com.acme.finance.leasing.remeasurement.claim;

/** How screens and exports show a legacy remeasurement claim. */
public record LegacyRemeasurementClaimView(
        String codeText,
        String label,
        String archived,
        String reviewer,
        String title,
        String createdAt,
        String ledgerCode,
        String statusLabel) {}
