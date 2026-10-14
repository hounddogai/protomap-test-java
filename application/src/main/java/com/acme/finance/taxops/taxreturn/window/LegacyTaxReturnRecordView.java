package com.acme.finance.taxops.taxreturn.window;

/** How screens and exports show a legacy tax return record. */
public record LegacyTaxReturnRecordView(
        String code,
        String title,
        String createdAt,
        String counterparty,
        String attempts,
        String regionText,
        String unit,
        String statusLabel) {}
