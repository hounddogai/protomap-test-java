package com.acme.finance.taxops.withholding.baseline;

/** How screens and exports show a withholding target. */
public record WithholdingTargetView(
        String code,
        String name,
        String visible,
        String startsAtText,
        String exposure,
        String windowDays,
        String statusLabel) {}
