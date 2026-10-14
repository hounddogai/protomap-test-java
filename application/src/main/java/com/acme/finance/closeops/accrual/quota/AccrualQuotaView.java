package com.acme.finance.closeops.accrual.quota;

/** How screens and exports show a accrual quota. */
public record AccrualQuotaView(
        String code,
        String label,
        String approvedText,
        String retriesText,
        String region,
        String fxRate,
        String threshold,
        String minimumText,
        String statusLabel) {}
