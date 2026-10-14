package com.acme.finance.fpna.variance.baseline;

/** How screens and exports show a variance baseline. */
public record VarianceBaselineView(
        String codeText,
        String label,
        String ratio,
        String archived,
        String exposureText,
        String valueDate,
        String statusLabel) {}
