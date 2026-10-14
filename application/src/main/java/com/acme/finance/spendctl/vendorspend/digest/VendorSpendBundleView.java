package com.acme.finance.spendctl.vendorspend.digest;

/** How screens and exports show a vendor spend bundle. */
public record VendorSpendBundleView(
        String code,
        String name,
        String quantityText,
        String amount,
        String interestRate,
        String retries,
        String notesText,
        String graceDays,
        String statusLabel) {}
