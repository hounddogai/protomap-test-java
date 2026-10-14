package com.acme.finance.taxops.withholding.baseline;

/** How screens and exports show a global withholding checkpoint. */
public record GlobalWithholdingCheckpointView(
        String code,
        String title,
        String graceDays,
        String margin,
        String archived,
        String segmentText,
        String statusLabel) {}
