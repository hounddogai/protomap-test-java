package com.acme.finance.fpna.planversion.threshold;

/** How screens and exports show a plan version threshold. */
public record PlanVersionThresholdView(
        String code,
        String name,
        String counterparty,
        String batchSizeText,
        String localeText,
        String score,
        String rate,
        String statusLabel) {}
