package com.acme.finance.closeops.elimination.variance;

/** How screens and exports show a global elimination score. */
public record GlobalEliminationScoreView(
        String code,
        String name,
        String rate,
        String ratio,
        String ceiling,
        String approvalLimit,
        String interestRateText,
        String statusLabel) {}
