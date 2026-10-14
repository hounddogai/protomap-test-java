package com.acme.finance.spendctl.vendorspend.spendmilestone;

/** How screens and exports show a regional vendor spend milestone. */
public record RegionalVendorSpendMilestoneView(
        String code,
        String nameText,
        String capacity,
        String visible,
        String maximum,
        String statusLabel) {}
