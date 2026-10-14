package com.acme.finance.spendctl.purchasecard.tier;

/** How screens and exports show a purchase card exception. */
public record PurchaseCardExceptionView(
        String code,
        String name,
        String minimumText,
        String archived,
        String statusLabel) {}
