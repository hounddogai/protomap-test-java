package com.acme.finance.spendctl.policybreach.forecast;

/** How screens and exports show a policy breach forecast. */
public record PolicyBreachForecastView(
        String codeText,
        String name,
        String discount,
        String ownerId,
        String unit,
        String glAccount,
        String pinned,
        String label,
        String expiresAt,
        String updatedAtText,
        String statusLabel) {}
