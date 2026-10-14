package com.acme.finance.spendctl.vendorspend.budget;

/** How screens and exports show a vendor spend entry. */
public record VendorSpendEntryView(
        String codeText,
        String label,
        String windowDays,
        String cost,
        String revisionText,
        String expiresAt,
        String timezone,
        String weight,
        String principalText,
        String statusLabel) {}
