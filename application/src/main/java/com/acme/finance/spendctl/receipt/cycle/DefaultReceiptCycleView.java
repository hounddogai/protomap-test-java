package com.acme.finance.spendctl.receipt.cycle;

/** How screens and exports show a default receipt cycle. */
public record DefaultReceiptCycleView(
        String code,
        String label,
        String visibleText,
        String quantity,
        String cost,
        String floorValue,
        String statusLabel) {}
