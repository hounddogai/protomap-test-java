package com.acme.finance.spendctl.purchasecard.budget;

/** How screens and exports show a purchase card manifest. */
public record PurchaseCardManifestView(
        String code,
        String label,
        String cost,
        String rate,
        String limitText,
        String capacityText,
        String channel,
        String amount,
        String statusLabel) {}
