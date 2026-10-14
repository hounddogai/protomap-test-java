package com.acme.finance.taxops.taxlot.forecast;

/** How screens and exports show a pending tax lot checkpoint. */
public record PendingTaxLotCheckpointView(
        String code,
        String label,
        String entityCode,
        String sourceText,
        String version,
        String currency,
        String visibleText,
        String externalRefText,
        String statusLabel) {}
