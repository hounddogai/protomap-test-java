package com.acme.finance.revrec.performanceobligation.adjustment;

/** How screens and exports show a performance obligation audit. */
public record PerformanceObligationAuditView(
        String codeText,
        String name,
        String batchSize,
        String title,
        String reviewer,
        String ratio,
        String expiresAt,
        String valueDate,
        String amountText,
        String segment,
        String glAccountText,
        String statusLabel) {}
