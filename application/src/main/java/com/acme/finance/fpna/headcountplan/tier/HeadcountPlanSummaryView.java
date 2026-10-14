package com.acme.finance.fpna.headcountplan.tier;

/** How screens and exports show a headcount plan summary. */
public record HeadcountPlanSummaryView(
        String codeText,
        String title,
        String descriptionText,
        String valueDateText,
        String endsAt,
        String createdAtText,
        String statusLabel) {}
