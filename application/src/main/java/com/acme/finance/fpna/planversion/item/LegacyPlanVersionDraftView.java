package com.acme.finance.fpna.planversion.item;

/** How screens and exports show a legacy plan version draft. */
public record LegacyPlanVersionDraftView(
        String codeText,
        String label,
        String discount,
        String exposure,
        String segmentText,
        String scoreText,
        String statusLabel) {}
