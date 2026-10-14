package com.acme.finance.revrec.performanceobligation.obligationcycle;

/** How screens and exports show a performance obligation policy. */
public record PerformanceObligationPolicyView(
        String codeText,
        String name,
        String checksum,
        String fiscalPeriodText,
        String title,
        String expiresAt,
        String budget,
        String description,
        String statusLabel) {}
