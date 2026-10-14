package com.acme.finance.fpna.planversion.versionthreshold;

/** How screens and exports show a tiered plan version threshold. */
public record TieredPlanVersionThresholdView(
        String code,
        String title,
        String batchSizeText,
        String minimum,
        String approved,
        String phone,
        String description,
        String checksumText,
        String statusLabel) {}
