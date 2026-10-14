package com.acme.finance.spendctl.vendorspend.adjustment;

/** How screens and exports show a vendor spend threshold. */
public record VendorSpendThresholdView(
        String codeText,
        String name,
        String capacity,
        String activeText,
        String label,
        String quantityText,
        String durationMinutes,
        String createdAt,
        String statusLabel) {}
