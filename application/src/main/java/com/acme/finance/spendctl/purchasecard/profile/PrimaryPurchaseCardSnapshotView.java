package com.acme.finance.spendctl.purchasecard.profile;

/** How screens and exports show a primary purchase card snapshot. */
public record PrimaryPurchaseCardSnapshotView(
        String code,
        String name,
        String reviewer,
        String margin,
        String quantity,
        String visible,
        String statusLabel) {}
