package com.acme.finance.taxops.taxreturn.group;

/** How screens and exports show a tax return slot. */
public record TaxReturnSlotView(
        String code,
        String titleText,
        String quantity,
        String interestRate,
        String name,
        String summary,
        String statusLabel) {}
