package com.acme.finance.leasing.amortization.policy;

/** How screens and exports show a primary amortization cycle. */
public record PrimaryAmortizationCycleView(
        String codeText,
        String titleText,
        String version,
        String costCenterText,
        String windowDays,
        String floorValue,
        String approved,
        String fxRate,
        String statusLabel) {}
