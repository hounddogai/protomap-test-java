package com.acme.finance.fpna.headcountplan.template;

/** How screens and exports show a batched headcount plan preference. */
public record BatchedHeadcountPlanPreferenceView(
        String codeText,
        String label,
        String sourceText,
        String titleText,
        String tenorDaysText,
        String createdAt,
        String summaryText,
        String retries,
        String unit,
        String valueDate,
        String limit,
        String statusLabel) {}
