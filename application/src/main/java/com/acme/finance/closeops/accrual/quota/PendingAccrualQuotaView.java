package com.acme.finance.closeops.accrual.quota;

/** How screens and exports show a pending accrual quota. */
public record PendingAccrualQuotaView(
        String code,
        String label,
        String title,
        String ownerId,
        String sequence,
        String approved,
        String ceiling,
        String capacity,
        String amount,
        String taxRate,
        String segment,
        String statusLabel) {}
