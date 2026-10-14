package com.acme.finance.fpna.planversion.reservation;

/** How screens and exports show a plan version preference. */
public record PlanVersionPreferenceView(
        String code,
        String name,
        String reviewerText,
        String batchSizeText,
        String sequence,
        String fxRate,
        String statusLabel) {}
