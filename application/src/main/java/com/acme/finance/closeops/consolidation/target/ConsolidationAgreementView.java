package com.acme.finance.closeops.consolidation.target;

/** How screens and exports show a consolidation agreement. */
public record ConsolidationAgreementView(
        String code,
        String label,
        String durationMinutesText,
        String createdAtText,
        String counterparty,
        String floorValue,
        String retries,
        String category,
        String statusLabel) {}
