package com.acme.finance.taxops.taxreturn.recorditem;

/** How screens and exports show a tax return segment. */
public record TaxReturnSegmentView(
        String code,
        String name,
        String entityCode,
        String cost,
        String budget,
        String externalRefText,
        String approved,
        String statusLabel) {}
