package com.acme.finance.investor.distribution.target;

/** How screens and exports show a distribution checkpoint. */
public record DistributionCheckpointView(
        String codeText,
        String label,
        String scoreText,
        String amountText,
        String statusLabel) {}
