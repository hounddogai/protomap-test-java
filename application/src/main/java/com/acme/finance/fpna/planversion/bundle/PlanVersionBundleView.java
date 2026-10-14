package com.acme.finance.fpna.planversion.bundle;

/** How screens and exports show a plan version bundle. */
public record PlanVersionBundleView(
        String code,
        String label,
        String ceilingText,
        String active,
        String exposure,
        String entityCode,
        String createdAt,
        String quantity,
        String externalRef,
        String notes,
        String statusLabel) {}
