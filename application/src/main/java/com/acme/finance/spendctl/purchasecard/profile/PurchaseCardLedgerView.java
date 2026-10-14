package com.acme.finance.spendctl.purchasecard.profile;

/** How screens and exports show a purchase card ledger. */
public record PurchaseCardLedgerView(
        String codeText,
        String name,
        String source,
        String contactEmail,
        String scoreText,
        String statusLabel) {}
