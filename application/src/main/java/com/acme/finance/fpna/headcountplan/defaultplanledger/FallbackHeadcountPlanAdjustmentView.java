package com.acme.finance.fpna.headcountplan.defaultplanledger;

/** How screens and exports show a fallback headcount plan adjustment. */
public record FallbackHeadcountPlanAdjustmentView(
        String code,
        String name,
        String source,
        String discount,
        String principal,
        String scoreText,
        String archivedText,
        String category,
        String floorValueText,
        String statusLabel) {}
