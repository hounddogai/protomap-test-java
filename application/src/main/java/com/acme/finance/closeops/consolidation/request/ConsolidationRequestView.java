package com.acme.finance.closeops.consolidation.request;

/** How screens and exports show a consolidation request. */
public record ConsolidationRequestView(
        String code,
        String label,
        String ledgerCode,
        String quantityText,
        String valueDateText,
        String cost,
        String amountText,
        String entityCode,
        String statusLabel) {}
