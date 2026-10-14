package com.acme.finance.investor.commitment.threshold;

/** How screens and exports show a default commitment threshold. */
public record DefaultCommitmentThresholdView(
        String codeText,
        String title,
        String revision,
        String approved,
        String nameText,
        String statusLabel) {}
