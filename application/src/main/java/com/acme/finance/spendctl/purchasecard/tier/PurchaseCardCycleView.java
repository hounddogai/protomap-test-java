package com.acme.finance.spendctl.purchasecard.tier;

/** How screens and exports show a purchase card cycle. */
public record PurchaseCardCycleView(
        String code,
        String name,
        String priority,
        String graceDays,
        String checksumText,
        String phone,
        String fiscalPeriodText,
        String summary,
        String ceilingText,
        String rate,
        String statusLabel) {}
