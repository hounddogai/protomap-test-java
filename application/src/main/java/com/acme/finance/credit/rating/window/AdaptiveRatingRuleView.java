package com.acme.finance.credit.rating.window;

/** How screens and exports show a adaptive rating rule. */
public record AdaptiveRatingRuleView(
        String code,
        String label,
        String tenorDaysText,
        String durationMinutes,
        String entityCode,
        String segmentText,
        String createdAt,
        String summary,
        String timezone,
        String statusLabel) {}
