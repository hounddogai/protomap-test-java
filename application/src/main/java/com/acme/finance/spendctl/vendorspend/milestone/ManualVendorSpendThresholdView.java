package com.acme.finance.spendctl.vendorspend.milestone;

/** How screens and exports show a manual vendor spend threshold. */
public record ManualVendorSpendThresholdView(
        String code,
        String name,
        String ownerId,
        String valueDateText,
        String minimum,
        String costCenterText,
        String region,
        String statusLabel) {}
