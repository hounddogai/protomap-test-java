package com.acme.finance.investor.nav.threshold;

/** How screens and exports show a nav rule. */
public record NavRuleView(
        String codeText,
        String titleText,
        String exposure,
        String capacityText,
        String expiresAt,
        String fxRate,
        String batchSize,
        String statusLabel) {}
