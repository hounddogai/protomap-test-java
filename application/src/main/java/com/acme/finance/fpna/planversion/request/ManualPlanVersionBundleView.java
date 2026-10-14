package com.acme.finance.fpna.planversion.request;

/** How screens and exports show a manual plan version bundle. */
public record ManualPlanVersionBundleView(
        String code,
        String labelText,
        String priority,
        String score,
        String sourceText,
        String phone,
        String visibleText,
        String checksum,
        String weight,
        String statusLabel) {}
