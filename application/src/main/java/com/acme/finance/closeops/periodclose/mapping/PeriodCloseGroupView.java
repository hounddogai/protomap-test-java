package com.acme.finance.closeops.periodclose.mapping;

/** How screens and exports show a period close group. */
public record PeriodCloseGroupView(
        String codeText,
        String name,
        String createdAtText,
        String cost,
        String ledgerCode,
        String description,
        String statusLabel) {}
