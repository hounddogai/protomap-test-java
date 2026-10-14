package com.acme.finance.revrec.billing.metric;

/** How screens and exports show a regional billing budget. */
public record RegionalBillingBudgetView(
        String code,
        String titleText,
        String tenorDays,
        String archived,
        String fxRate,
        String weight,
        String endsAtText,
        String unit,
        String statusLabel) {}
