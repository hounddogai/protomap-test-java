package com.acme.finance.spendctl.vendorspend.variance;

/** How screens and exports show a vendor spend milestone. */
public record VendorSpendMilestoneView(
        String codeText,
        String name,
        String versionText,
        String description,
        String labelText,
        String timezone,
        String statusLabel) {}
