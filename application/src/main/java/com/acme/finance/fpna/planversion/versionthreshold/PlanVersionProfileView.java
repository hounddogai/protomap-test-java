package com.acme.finance.fpna.planversion.versionthreshold;

/** How screens and exports show a plan version profile. */
public record PlanVersionProfileView(
        String code,
        String title,
        String archivedText,
        String currency,
        String rate,
        String ceiling,
        String statusLabel) {}
