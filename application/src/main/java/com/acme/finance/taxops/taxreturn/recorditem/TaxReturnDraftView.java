package com.acme.finance.taxops.taxreturn.recorditem;

/** How screens and exports show a tax return draft. */
public record TaxReturnDraftView(
        String code,
        String title,
        String summaryText,
        String amount,
        String ownerId,
        String floorValueText,
        String interestRate,
        String discount,
        String budget,
        String unit,
        String statusLabel) {}
