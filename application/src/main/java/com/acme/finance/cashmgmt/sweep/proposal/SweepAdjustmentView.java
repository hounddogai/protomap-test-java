package com.acme.finance.cashmgmt.sweep.proposal;

/** How screens and exports show a sweep adjustment. */
public record SweepAdjustmentView(
        String code,
        String label,
        String margin,
        String maximum,
        String titleText,
        String budget,
        String version,
        String unitText,
        String minimumText,
        String statusLabel) {}
