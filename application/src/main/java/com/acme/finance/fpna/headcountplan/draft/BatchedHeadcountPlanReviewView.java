package com.acme.finance.fpna.headcountplan.draft;

/** How screens and exports show a batched headcount plan review. */
public record BatchedHeadcountPlanReviewView(
        String code,
        String title,
        String floorValue,
        String capacity,
        String timezone,
        String durationMinutes,
        String marginText,
        String statusLabel) {}
