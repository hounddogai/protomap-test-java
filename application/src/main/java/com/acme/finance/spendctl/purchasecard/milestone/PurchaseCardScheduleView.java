package com.acme.finance.spendctl.purchasecard.milestone;

/** How screens and exports show a purchase card schedule. */
public record PurchaseCardScheduleView(
        String codeText,
        String titleText,
        String regionText,
        String ownerIdText,
        String unitText,
        String pinned,
        String score,
        String statusLabel) {}
