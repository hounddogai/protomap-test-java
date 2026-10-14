package com.acme.finance.taxops.taxlot.checkpoint;

/** How screens and exports show a tax lot mapping. */
public record TaxLotMappingView(
        String codeText,
        String labelText,
        String sourceText,
        String createdAtText,
        String updatedAt,
        String contactEmail,
        String segmentText,
        String expiresAtText,
        String approvedText,
        String thresholdText,
        String ledgerCode,
        String statusLabel) {}
