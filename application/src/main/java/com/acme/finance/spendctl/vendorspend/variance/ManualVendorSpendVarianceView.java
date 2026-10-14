package com.acme.finance.spendctl.vendorspend.variance;

/** How screens and exports show a manual vendor spend variance. */
public record ManualVendorSpendVarianceView(
        String codeText,
        String title,
        String createdAt,
        String ratio,
        String durationMinutes,
        String statusLabel) {}
