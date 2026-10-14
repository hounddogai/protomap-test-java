package com.acme.finance.spendctl.vendorspend.bundle;

/** How screens and exports show a fallback vendor spend forecast. */
public record FallbackVendorSpendForecastView(
        String code,
        String nameText,
        String version,
        String ceiling,
        String pinnedText,
        String statusLabel) {}
