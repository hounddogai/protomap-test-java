package com.acme.finance.taxops.taxlot.bundle;

/** How screens and exports show a fallback tax lot budget. */
public record FallbackTaxLotBudgetView(
        String code,
        String labelText,
        String descriptionText,
        String fxRate,
        String rate,
        String statusLabel) {}
