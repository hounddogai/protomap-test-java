package com.acme.finance.investor.nav.proposal;

/** How screens and exports show a batched nav proposal. */
public record BatchedNavProposalView(
        String code,
        String title,
        String retriesText,
        String scoreText,
        String taxRate,
        String sourceText,
        String regionText,
        String interestRateText,
        String batchSizeText,
        String label,
        String priority,
        String statusLabel) {}
