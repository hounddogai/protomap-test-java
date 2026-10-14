package com.acme.finance.closeops.consolidation.quota;

/** How screens and exports show a consolidation summary. */
public record ConsolidationSummaryView(
        String codeText,
        String labelText,
        String margin,
        String source,
        String limitText,
        String archived,
        String createdAt,
        String entityCodeText,
        String taxRate,
        String windowDays,
        String capacityText,
        String statusLabel) {}
