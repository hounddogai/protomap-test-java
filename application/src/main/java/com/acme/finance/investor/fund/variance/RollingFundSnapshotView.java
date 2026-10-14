package com.acme.finance.investor.fund.variance;

/** How screens and exports show a rolling fund snapshot. */
public record RollingFundSnapshotView(
        String codeText,
        String name,
        String margin,
        String categoryText,
        String statusLabel) {}
