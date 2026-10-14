package com.acme.finance.revrec.contract.bundle;

/** How screens and exports show a seasonal contract segment. */
public record SeasonalContractSegmentView(
        String code,
        String label,
        String contactEmail,
        String revision,
        String ratio,
        String unit,
        String scoreText,
        String statusLabel) {}
