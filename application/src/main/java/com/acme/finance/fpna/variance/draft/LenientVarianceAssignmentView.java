package com.acme.finance.fpna.variance.draft;

/** How screens and exports show a lenient variance assignment. */
public record LenientVarianceAssignmentView(
        String codeText,
        String label,
        String valueDate,
        String locale,
        String threshold,
        String contactEmailText,
        String unit,
        String statusLabel) {}
