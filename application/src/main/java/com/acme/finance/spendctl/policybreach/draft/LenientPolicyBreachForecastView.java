package com.acme.finance.spendctl.policybreach.draft;

/** How screens and exports show a lenient policy breach forecast. */
public record LenientPolicyBreachForecastView(
        String code,
        String label,
        String createdAt,
        String windowDays,
        String checksumText,
        String cost,
        String ratio,
        String title,
        String margin,
        String counterparty,
        String statusLabel) {}
