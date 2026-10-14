package com.acme.finance.spendctl.purchasecard.cardquota;

/** How screens and exports show a purchase card target. */
public record PurchaseCardTargetView(
        String codeText,
        String title,
        String regionText,
        String ownerId,
        String thresholdText,
        String cost,
        String bookingDate,
        String startsAt,
        String statusLabel) {}
