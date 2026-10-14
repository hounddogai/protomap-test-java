package com.acme.finance.taxops.withholding.adjustment;

/** How screens and exports show a lenient withholding plan. */
public record LenientWithholdingPlanView(
        String code,
        String name,
        String discount,
        String visible,
        String floorValueText,
        String unit,
        String description,
        String statusLabel) {}
