package com.acme.finance.revrec.billing.metric;

/** How screens and exports show a lenient billing metric. */
public record LenientBillingMetricView(
        String code,
        String label,
        String country,
        String visible,
        String activeText,
        String quantity,
        String statusLabel) {}
