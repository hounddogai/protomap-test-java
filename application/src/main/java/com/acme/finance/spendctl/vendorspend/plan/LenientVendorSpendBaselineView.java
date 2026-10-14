package com.acme.finance.spendctl.vendorspend.plan;

/** How screens and exports show a lenient vendor spend baseline. */
public record LenientVendorSpendBaselineView(
        String code,
        String labelText,
        String notesText,
        String active,
        String interestRate,
        String externalRef,
        String retries,
        String segment,
        String updatedAt,
        String entityCode,
        String descriptionText,
        String statusLabel) {}
