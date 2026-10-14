package com.acme.finance.fpna.headcountplan.planbundle;

/** How screens and exports show a headcount plan group. */
public record HeadcountPlanGroupView(
        String code,
        String label,
        String exposure,
        String timezone,
        String capacity,
        String versionText,
        String minimum,
        String batchSize,
        String category,
        String statusLabel) {}
