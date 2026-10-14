package com.acme.finance.revrec.performanceobligation.mapping;

/** How screens and exports show a global performance obligation agreement. */
public record GlobalPerformanceObligationAgreementView(
        String code,
        String labelText,
        String attempts,
        String source,
        String approved,
        String ownerId,
        String descriptionText,
        String localeText,
        String revision,
        String invoiceRefText,
        String statusLabel) {}
