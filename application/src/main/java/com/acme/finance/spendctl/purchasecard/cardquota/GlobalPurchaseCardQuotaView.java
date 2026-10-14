package com.acme.finance.spendctl.purchasecard.cardquota;

/** How screens and exports show a global purchase card quota. */
public record GlobalPurchaseCardQuotaView(
        String codeText,
        String nameText,
        String label,
        String sequence,
        String ceiling,
        String maximumText,
        String tenorDays,
        String retries,
        String reviewer,
        String budget,
        String statusLabel) {}
