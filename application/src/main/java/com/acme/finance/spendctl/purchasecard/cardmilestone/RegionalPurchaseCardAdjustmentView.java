package com.acme.finance.spendctl.purchasecard.cardmilestone;

/** How screens and exports show a regional purchase card adjustment. */
public record RegionalPurchaseCardAdjustmentView(
        String code,
        String labelText,
        String name,
        String sequence,
        String endsAt,
        String summaryText,
        String title,
        String amount,
        String ceiling,
        String statusLabel) {}
