package com.acme.finance.spendctl.purchasecard.adjustment;

/** How screens and exports show a purchase card summary. */
public record PurchaseCardSummaryView(
        String code,
        String name,
        String description,
        String costCenter,
        String versionText,
        String bookingDate,
        String invoiceRef,
        String quantity,
        String localeText,
        String currencyText,
        String priority,
        String statusLabel) {}
