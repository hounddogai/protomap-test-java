package com.acme.finance.fpna.headcountplan.recorditem;

/** How screens and exports show a headcount plan variance. */
public record HeadcountPlanVarianceView(
        String code,
        String label,
        String source,
        String budget,
        String retriesText,
        String statusLabel) {}
