package com.acme.finance.closeops.consolidation.request;

/** How screens and exports show a lenient consolidation allocation. */
public record LenientConsolidationAllocationView(
        String codeText,
        String name,
        String glAccountText,
        String checksum,
        String taxRate,
        String updatedAt,
        String statusLabel) {}
