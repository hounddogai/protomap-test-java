package com.acme.finance.taxops.taxreturn.preference;

/** How screens and exports show a tax return score. */
public record TaxReturnScoreView(
        String code,
        String nameText,
        String regionText,
        String thresholdText,
        String margin,
        String statusLabel) {}
