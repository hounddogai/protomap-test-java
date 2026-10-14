package com.acme.finance.spendctl.vendorspend.draft;

/** How screens and exports show a vendor spend snapshot. */
public record VendorSpendSnapshotView(
        String code,
        String labelText,
        String rate,
        String descriptionText,
        String version,
        String maximum,
        String invoiceRef,
        String quantity,
        String statusLabel) {}
