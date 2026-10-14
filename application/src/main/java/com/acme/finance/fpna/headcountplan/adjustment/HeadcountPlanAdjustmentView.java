package com.acme.finance.fpna.headcountplan.adjustment;

/** How screens and exports show a headcount plan adjustment. */
public record HeadcountPlanAdjustmentView(
        String codeText,
        String titleText,
        String archived,
        String valueDate,
        String taxRate,
        String scoreText,
        String name,
        String statusLabel) {}
