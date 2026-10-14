package com.acme.finance.fpna.variance.target;

/** How screens and exports show a legacy variance target. */
public record LegacyVarianceTargetView(
        String code,
        String name,
        String reviewer,
        String sequence,
        String costCenterText,
        String statusLabel) {}
