package com.acme.finance.fpna.headcountplan.recorditem;

/** How screens and exports show a headcount plan snapshot. */
public record HeadcountPlanSnapshotView(
        String codeText,
        String label,
        String batchSizeText,
        String startsAt,
        String localeText,
        String fiscalPeriod,
        String title,
        String descriptionText,
        String budget,
        String externalRefText,
        String reviewerText,
        String statusLabel) {}
