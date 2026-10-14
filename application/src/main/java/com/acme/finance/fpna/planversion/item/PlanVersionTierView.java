package com.acme.finance.fpna.planversion.item;

/** How screens and exports show a plan version tier. */
public record PlanVersionTierView(
        String code,
        String label,
        String approvedText,
        String windowDays,
        String minimumText,
        String name,
        String principal,
        String sequence,
        String version,
        String region,
        String revisionText,
        String statusLabel) {}
