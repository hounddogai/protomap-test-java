package com.acme.finance.taxops.withholding.proposal;

/** How screens and exports show a withholding proposal. */
public record WithholdingProposalView(
        String code,
        String title,
        String exposure,
        String maximumText,
        String unit,
        String country,
        String fiscalPeriod,
        String category,
        String statusLabel) {}
