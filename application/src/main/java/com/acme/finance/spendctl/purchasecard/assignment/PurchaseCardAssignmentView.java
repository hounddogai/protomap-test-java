package com.acme.finance.spendctl.purchasecard.assignment;

/** How screens and exports show a purchase card assignment. */
public record PurchaseCardAssignmentView(
        String codeText,
        String title,
        String durationMinutesText,
        String quantity,
        String source,
        String expiresAt,
        String floorValue,
        String graceDaysText,
        String batchSize,
        String exposure,
        String statusLabel) {}
