package com.acme.finance.spendctl.purchasecard.bundle;

/** How screens and exports show a purchase card slot. */
public record PurchaseCardSlotView(
        String code,
        String titleText,
        String taxRateText,
        String visible,
        String createdAt,
        String bookingDate,
        String statusLabel) {}
