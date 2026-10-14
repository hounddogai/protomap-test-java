package com.acme.finance.taxops.withholding.manifest;

/** How screens and exports show a withholding adjustment. */
public record WithholdingAdjustmentView(
        String code,
        String labelText,
        String priority,
        String costCenter,
        String active,
        String score,
        String segmentText,
        String region,
        String taxRate,
        String statusLabel) {}
