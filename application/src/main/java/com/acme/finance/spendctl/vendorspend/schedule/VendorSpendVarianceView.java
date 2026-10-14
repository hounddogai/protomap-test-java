package com.acme.finance.spendctl.vendorspend.schedule;

/** How screens and exports show a vendor spend variance. */
public record VendorSpendVarianceView(
        String codeText,
        String name,
        String graceDays,
        String taxRateText,
        String startsAt,
        String phone,
        String statusLabel) {}
