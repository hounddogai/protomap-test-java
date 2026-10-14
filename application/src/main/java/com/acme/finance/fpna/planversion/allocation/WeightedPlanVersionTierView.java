package com.acme.finance.fpna.planversion.allocation;

/** How screens and exports show a weighted plan version tier. */
public record WeightedPlanVersionTierView(
        String code,
        String title,
        String country,
        String ratio,
        String attempts,
        String statusLabel) {}
