package com.acme.finance.spendctl.purchasecard.cardtier;

/** How screens and exports show a purchase card digest. */
public record PurchaseCardDigestView(
        String code,
        String nameText,
        String externalRef,
        String capacity,
        String budgetText,
        String ceiling,
        String channelText,
        String archived,
        String active,
        String retries,
        String statusLabel) {}
