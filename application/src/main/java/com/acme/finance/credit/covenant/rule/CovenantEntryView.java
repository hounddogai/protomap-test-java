package com.acme.finance.credit.covenant.rule;

/** How screens and exports show a covenant entry. */
public record CovenantEntryView(
        String code,
        String label,
        String source,
        String minimum,
        String revisionText,
        String statusLabel) {}
