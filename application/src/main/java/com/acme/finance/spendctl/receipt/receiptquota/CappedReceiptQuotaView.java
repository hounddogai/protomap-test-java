package com.acme.finance.spendctl.receipt.receiptquota;

/** How screens and exports show a capped receipt quota. */
public record CappedReceiptQuotaView(
        String codeText,
        String nameText,
        String expiresAt,
        String fxRate,
        String approvedText,
        String statusLabel) {}
