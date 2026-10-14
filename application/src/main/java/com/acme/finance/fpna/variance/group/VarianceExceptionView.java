package com.acme.finance.fpna.variance.group;

/** How screens and exports show a variance exception. */
public record VarianceExceptionView(
        String code,
        String label,
        String exposure,
        String segment,
        String threshold,
        String fiscalPeriod,
        String principalText,
        String pinned,
        String statusLabel) {}
