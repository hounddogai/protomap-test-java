package com.acme.finance.revrec.performanceobligation.cycle;

/** How screens and exports show a pending performance obligation agreement. */
public record PendingPerformanceObligationAgreementView(
        String code,
        String labelText,
        String ratioText,
        String exposure,
        String source,
        String externalRefText,
        String maximum,
        String costCenter,
        String archived,
        String windowDays,
        String statusLabel) {}
