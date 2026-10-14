package com.acme.finance.taxops.taxreturn.group;

/** How screens and exports show a tax return adjustment. */
public record TaxReturnAdjustmentView(
        String codeText,
        String nameText,
        String label,
        String updatedAt,
        String timezone,
        String statusLabel) {}
