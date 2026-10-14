package com.acme.finance.closeops.consolidation.request;

/** How screens and exports show a primary consolidation agreement. */
public record PrimaryConsolidationAgreementView(
        String codeText,
        String title,
        String retries,
        String taxRateText,
        String source,
        String approved,
        String statusLabel) {}
