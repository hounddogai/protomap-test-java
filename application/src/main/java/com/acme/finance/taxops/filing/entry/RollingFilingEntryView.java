package com.acme.finance.taxops.filing.entry;

/** How screens and exports show a rolling filing entry. */
public record RollingFilingEntryView(
        String codeText,
        String label,
        String limit,
        String amount,
        String exposureText,
        String name,
        String activeText,
        String statusLabel) {}
