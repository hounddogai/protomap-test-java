package com.acme.finance.fpna.planversion.recorditem;

/** How screens and exports show a weighted plan version segment. */
public record WeightedPlanVersionSegmentView(
        String code,
        String name,
        String retries,
        String minimum,
        String visible,
        String floorValue,
        String durationMinutes,
        String statusLabel) {}
