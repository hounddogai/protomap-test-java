package com.acme.finance.investor.distribution.proposal;

/** How screens and exports show a pending distribution rule. */
public record PendingDistributionRuleView(
        String codeText,
        String label,
        String unit,
        String taxRateText,
        String interestRate,
        String archived,
        String statusLabel) {}
