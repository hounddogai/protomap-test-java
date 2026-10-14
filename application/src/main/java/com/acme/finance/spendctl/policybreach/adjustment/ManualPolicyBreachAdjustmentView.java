package com.acme.finance.spendctl.policybreach.adjustment;

/** How screens and exports show a manual policy breach adjustment. */
public record ManualPolicyBreachAdjustmentView(
        String code,
        String label,
        String fxRateText,
        String segmentText,
        String timezone,
        String entityCode,
        String statusLabel) {}
