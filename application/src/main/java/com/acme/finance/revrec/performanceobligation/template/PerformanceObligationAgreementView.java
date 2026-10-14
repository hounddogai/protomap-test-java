package com.acme.finance.revrec.performanceobligation.template;

/** How screens and exports show a performance obligation agreement. */
public record PerformanceObligationAgreementView(
        String code,
        String label,
        String ownerIdText,
        String notes,
        String localeText,
        String entityCode,
        String attempts,
        String statusLabel) {}
