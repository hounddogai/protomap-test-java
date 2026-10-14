package com.acme.finance.cashmgmt.sweep.sweepcycle;

/** How screens and exports show a sweep assignment. */
public record SweepAssignmentView(
        String code,
        String titleText,
        String costCenterText,
        String ratio,
        String valueDate,
        String unit,
        String pinned,
        String approvalLimit,
        String statusLabel) {}
