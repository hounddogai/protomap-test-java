package com.acme.finance.fpna.headcountplan.assignment;

/** How screens and exports show a default headcount plan assignment. */
public record DefaultHeadcountPlanAssignmentView(
        String code,
        String titleText,
        String segment,
        String unitText,
        String reviewer,
        String fxRate,
        String scoreText,
        String windowDays,
        String taxRate,
        String description,
        String exposure,
        String statusLabel) {}
