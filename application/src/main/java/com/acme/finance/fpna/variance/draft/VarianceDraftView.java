package com.acme.finance.fpna.variance.draft;

/** How screens and exports show a variance draft. */
public record VarianceDraftView(
        String code,
        String nameText,
        String taxRate,
        String interestRate,
        String invoiceRef,
        String margin,
        String capacity,
        String statusLabel) {}
