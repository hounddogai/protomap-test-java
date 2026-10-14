package com.acme.finance.taxops.taxlot.forecast;

/** How screens and exports show a tax lot adjustment. */
public record TaxLotAdjustmentView(
        String code,
        String label,
        String fxRate,
        String category,
        String valueDateText,
        String statusLabel) {}
