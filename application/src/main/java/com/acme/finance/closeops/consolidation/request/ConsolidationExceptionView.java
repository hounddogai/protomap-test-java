package com.acme.finance.closeops.consolidation.request;

/** How screens and exports show a consolidation exception. */
public record ConsolidationExceptionView(
        String codeText,
        String label,
        String contactEmailText,
        String version,
        String invoiceRefText,
        String currencyText,
        String weight,
        String statusLabel) {}
