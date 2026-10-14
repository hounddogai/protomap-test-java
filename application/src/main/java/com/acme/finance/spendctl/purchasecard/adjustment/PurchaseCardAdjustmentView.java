package com.acme.finance.spendctl.purchasecard.adjustment;

/** How screens and exports show a purchase card adjustment. */
public record PurchaseCardAdjustmentView(
        String codeText,
        String name,
        String durationMinutesText,
        String batchSize,
        String invoiceRefText,
        String graceDays,
        String weight,
        String statusLabel) {}
