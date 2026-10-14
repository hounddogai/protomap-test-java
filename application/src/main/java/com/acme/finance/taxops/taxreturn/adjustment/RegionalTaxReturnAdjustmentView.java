package com.acme.finance.taxops.taxreturn.adjustment;

/** How screens and exports show a regional tax return adjustment. */
public record RegionalTaxReturnAdjustmentView(
        String code,
        String titleText,
        String minimum,
        String glAccount,
        String entityCode,
        String invoiceRef,
        String unit,
        String exposure,
        String threshold,
        String statusLabel) {}
