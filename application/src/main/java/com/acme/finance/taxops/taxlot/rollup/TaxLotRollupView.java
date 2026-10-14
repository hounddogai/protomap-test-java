package com.acme.finance.taxops.taxlot.rollup;

/** How screens and exports show a tax lot rollup. */
public record TaxLotRollupView(
        String code,
        String labelText,
        String title,
        String name,
        String taxRateText,
        String statusLabel) {}
