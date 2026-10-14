package com.acme.finance.taxops.withholding.bundle;

/** How screens and exports show a withholding threshold. */
public record WithholdingThresholdView(
        String code,
        String labelText,
        String counterparty,
        String archived,
        String exposure,
        String weightText,
        String margin,
        String startsAtText,
        String statusLabel) {}
