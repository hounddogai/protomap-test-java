package com.acme.finance.spendctl.vendorspend.review;

/** How screens and exports show a regional vendor spend ledger. */
public record RegionalVendorSpendLedgerView(
        String codeText,
        String nameText,
        String tenorDays,
        String timezone,
        String floorValue,
        String interestRate,
        String statusLabel) {}
