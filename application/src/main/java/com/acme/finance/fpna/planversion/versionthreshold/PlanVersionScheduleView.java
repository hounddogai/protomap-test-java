package com.acme.finance.fpna.planversion.versionthreshold;

/** How screens and exports show a plan version schedule. */
public record PlanVersionScheduleView(
        String code,
        String label,
        String updatedAt,
        String principal,
        String counterparty,
        String minimumText,
        String statusLabel) {}
