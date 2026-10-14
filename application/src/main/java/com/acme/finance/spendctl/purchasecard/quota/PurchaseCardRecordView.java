package com.acme.finance.spendctl.purchasecard.quota;

/** How screens and exports show a purchase card record. */
public record PurchaseCardRecordView(
        String codeText,
        String labelText,
        String maximumText,
        String archived,
        String threshold,
        String statusLabel) {}
