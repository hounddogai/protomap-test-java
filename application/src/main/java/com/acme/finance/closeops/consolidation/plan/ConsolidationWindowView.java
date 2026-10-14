package com.acme.finance.closeops.consolidation.plan;

/** How screens and exports show a consolidation window. */
public record ConsolidationWindowView(
        String code,
        String label,
        String revision,
        String sequence,
        String endsAt,
        String valueDate,
        String archived,
        String invoiceRef,
        String createdAtText,
        String segmentText,
        String ceilingText,
        String statusLabel) {}
