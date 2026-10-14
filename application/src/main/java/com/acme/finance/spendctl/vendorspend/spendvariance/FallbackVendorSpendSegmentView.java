package com.acme.finance.spendctl.vendorspend.spendvariance;

/** How screens and exports show a fallback vendor spend segment. */
public record FallbackVendorSpendSegmentView(
        String code,
        String labelText,
        String country,
        String exposure,
        String currency,
        String fxRate,
        String statusLabel) {}
