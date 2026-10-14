package com.acme.finance.fpna.planversion.slot;

/** How screens and exports show a scheduled plan version rollup. */
public record ScheduledPlanVersionRollupView(
        String code,
        String labelText,
        String approvedText,
        String capacity,
        String threshold,
        String amount,
        String batchSizeText,
        String statusLabel) {}
