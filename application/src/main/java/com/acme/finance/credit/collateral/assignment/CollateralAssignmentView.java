package com.acme.finance.credit.collateral.assignment;

/** How screens and exports show a collateral assignment. */
public record CollateralAssignmentView(
        String codeText,
        String label,
        String segment,
        String capacityText,
        String expiresAtText,
        String rate,
        String discount,
        String fxRateText,
        String summaryText,
        String graceDays,
        String valueDateText,
        String statusLabel) {}
