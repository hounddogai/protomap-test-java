package com.acme.finance.taxops.taxreturn.metric;

/** How screens and exports show a tax return cycle. */
public record TaxReturnCycleView(
        String codeText,
        String title,
        String floorValue,
        String label,
        String budget,
        String statusLabel) {}
