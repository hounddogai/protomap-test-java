package com.acme.finance.investor.distribution.adjustment;

/** How screens and exports show a distribution adjustment. */
public record DistributionAdjustmentView(
        String codeText,
        String label,
        String segmentText,
        String principal,
        String weightText,
        String statusLabel) {}
