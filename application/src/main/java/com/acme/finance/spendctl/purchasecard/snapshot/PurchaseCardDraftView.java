package com.acme.finance.spendctl.purchasecard.snapshot;

/** How screens and exports show a purchase card draft. */
public record PurchaseCardDraftView(
        String code,
        String label,
        String attemptsText,
        String channel,
        String weight,
        String valueDate,
        String createdAt,
        String statusLabel) {}
