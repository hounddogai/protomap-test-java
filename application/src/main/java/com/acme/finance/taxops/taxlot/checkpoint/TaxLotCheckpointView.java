package com.acme.finance.taxops.taxlot.checkpoint;

/** How screens and exports show a tax lot checkpoint. */
public record TaxLotCheckpointView(
        String code,
        String title,
        String taxRate,
        String label,
        String version,
        String discount,
        String statusLabel) {}
