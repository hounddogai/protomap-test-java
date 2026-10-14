package com.acme.finance.revrec.performanceobligation.template;

/** How screens and exports show a performance obligation override. */
public record PerformanceObligationOverrideView(
        String code,
        String nameText,
        String margin,
        String glAccount,
        String costText,
        String fiscalPeriod,
        String maximumText,
        String title,
        String archived,
        String regionText,
        String statusLabel) {}
