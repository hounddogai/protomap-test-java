package com.acme.finance.taxops.taxreturn.window;

/** How screens and exports show a tax return window. */
public record TaxReturnWindowView(
        String code,
        String name,
        String regionText,
        String tenorDays,
        String costCenter,
        String batchSize,
        String valueDate,
        String statusLabel) {}
