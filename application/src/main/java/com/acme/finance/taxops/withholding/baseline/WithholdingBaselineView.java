package com.acme.finance.taxops.withholding.baseline;

/** How screens and exports show a withholding baseline. */
public record WithholdingBaselineView(
        String code,
        String name,
        String ownerId,
        String rateText,
        String entityCodeText,
        String minimum,
        String capacity,
        String statusLabel) {}
