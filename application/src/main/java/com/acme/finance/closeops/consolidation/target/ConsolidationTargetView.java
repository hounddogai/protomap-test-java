package com.acme.finance.closeops.consolidation.target;

/** How screens and exports show a consolidation target. */
public record ConsolidationTargetView(
        String code,
        String titleText,
        String description,
        String attempts,
        String expiresAt,
        String externalRefText,
        String statusLabel) {}
