package com.acme.finance.leasing.amortization.template;

/** How screens and exports show a amortization profile. */
public record AmortizationProfileView(
        String codeText,
        String labelText,
        String fxRate,
        String channel,
        String retries,
        String source,
        String quantity,
        String taxRate,
        String graceDays,
        String locale,
        String statusLabel) {}
