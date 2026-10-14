package com.acme.finance.leasing.renewal.window;

/** How screens and exports show a renewal mapping. */
public record RenewalMappingView(
        String codeText,
        String label,
        String notes,
        String ledgerCode,
        String counterparty,
        String channel,
        String fxRate,
        String description,
        String checksum,
        String budget,
        String statusLabel) {}
