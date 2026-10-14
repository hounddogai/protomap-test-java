package com.acme.finance.fpna.headcountplan.draft;

/** How screens and exports show a regional headcount plan group. */
public record RegionalHeadcountPlanGroupView(
        String codeText,
        String title,
        String costCenterText,
        String source,
        String taxRateText,
        String createdAt,
        String contactEmail,
        String priorityText,
        String summary,
        String statusLabel) {}
