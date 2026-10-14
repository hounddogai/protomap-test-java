package com.acme.finance.taxops.taxreturn.metric;

/** How screens and exports show a tax return record. */
public record TaxReturnRecordView(
        String code,
        String label,
        String name,
        String retries,
        String externalRef,
        String statusLabel) {}
