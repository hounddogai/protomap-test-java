package com.acme.finance.regreport.validation.rollup;

/** How screens and exports show a validation rollup. */
public record ValidationRollupView(
        String code,
        String name,
        String tenorDays,
        String marginText,
        String amount,
        String statusLabel) {}
