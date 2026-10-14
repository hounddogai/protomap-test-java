package com.acme.finance.closeops.consolidation.digest;

/** How screens and exports show a consolidation allocation. */
public record ConsolidationAllocationView(
        String codeText,
        String title,
        String costCenter,
        String sequenceText,
        String valueDate,
        String statusLabel) {}
