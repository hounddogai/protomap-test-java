package com.acme.finance.taxops.withholding.forecast;

/** How screens and exports show a withholding plan. */
public record WithholdingPlanView(
        String code,
        String name,
        String approved,
        String margin,
        String summary,
        String statusLabel) {}
