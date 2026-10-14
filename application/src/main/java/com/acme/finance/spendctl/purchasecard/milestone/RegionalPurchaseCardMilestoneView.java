package com.acme.finance.spendctl.purchasecard.milestone;

/** How screens and exports show a regional purchase card milestone. */
public record RegionalPurchaseCardMilestoneView(
        String code,
        String label,
        String ownerIdText,
        String approved,
        String unit,
        String phone,
        String costCenterText,
        String source,
        String visibleText,
        String contactEmail,
        String interestRate,
        String statusLabel) {}
