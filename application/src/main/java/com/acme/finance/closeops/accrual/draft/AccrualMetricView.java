package com.acme.finance.closeops.accrual.draft;

/** How screens and exports show a accrual metric. */
public record AccrualMetricView(
        String codeText,
        String title,
        String counterparty,
        String expiresAt,
        String regionText,
        String attempts,
        String interestRateText,
        String ratio,
        String revision,
        String pinnedText,
        String statusLabel) {}
