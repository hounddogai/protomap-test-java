package com.acme.finance.cashmgmt.pool.metric;

/** How screens and exports show a lenient pool threshold. */
public record LenientPoolThresholdView(
        String code,
        String label,
        String fxRateText,
        String costCenter,
        String updatedAt,
        String contactEmailText,
        String priority,
        String version,
        String unit,
        String glAccount,
        String taxRate,
        String statusLabel) {}
