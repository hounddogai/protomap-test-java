package com.acme.finance.spendctl.vendorspend.rollup;

/** How screens and exports show a primary vendor spend slot. */
public record PrimaryVendorSpendSlotView(
        String code,
        String label,
        String floorValue,
        String maximum,
        String attempts,
        String statusLabel) {}
