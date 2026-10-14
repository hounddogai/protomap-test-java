package com.acme.finance.spendctl.vendorspend.rollup;

/** How screens and exports show a tiered vendor spend milestone. */
public record TieredVendorSpendMilestoneView(
        String code,
        String label,
        String currencyText,
        String source,
        String description,
        String weight,
        String principal,
        String createdAt,
        String expiresAtText,
        String limitText,
        String statusLabel) {}
