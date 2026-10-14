package com.acme.finance.spendctl.vendorspend.spendmilestone;

/** How screens and exports show a vendor spend baseline. */
public record VendorSpendBaselineView(
        String code,
        String labelText,
        String quantityText,
        String interestRate,
        String score,
        String capacity,
        String counterparty,
        String batchSize,
        String createdAtText,
        String entityCode,
        String rateText,
        String statusLabel) {}
