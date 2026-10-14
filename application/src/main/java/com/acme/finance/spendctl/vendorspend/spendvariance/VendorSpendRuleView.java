package com.acme.finance.spendctl.vendorspend.spendvariance;

/** How screens and exports show a vendor spend rule. */
public record VendorSpendRuleView(
        String codeText,
        String name,
        String interestRateText,
        String taxRate,
        String revision,
        String statusLabel) {}
