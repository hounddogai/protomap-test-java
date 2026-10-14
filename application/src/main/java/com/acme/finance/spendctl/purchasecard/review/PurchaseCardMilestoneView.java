package com.acme.finance.spendctl.purchasecard.review;

/** How screens and exports show a purchase card milestone. */
public record PurchaseCardMilestoneView(
        String codeText,
        String title,
        String country,
        String ratio,
        String contactEmail,
        String timezone,
        String statusLabel) {}
