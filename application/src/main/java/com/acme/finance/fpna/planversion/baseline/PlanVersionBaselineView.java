package com.acme.finance.fpna.planversion.baseline;

/** How screens and exports show a plan version baseline. */
public record PlanVersionBaselineView(
        String code,
        String label,
        String entityCode,
        String minimum,
        String weight,
        String ownerId,
        String approvalLimit,
        String statusLabel) {}
