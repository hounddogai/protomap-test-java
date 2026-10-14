package com.acme.finance.spendctl.purchasecard.score;

/** How screens and exports show a legacy purchase card slot. */
public record LegacyPurchaseCardSlotView(
        String codeText,
        String label,
        String country,
        String margin,
        String segment,
        String statusLabel) {}
