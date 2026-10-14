package com.acme.finance.closeops.consolidation.consolidationrule;

/** How screens and exports show a consolidation draft. */
public record ConsolidationDraftView(
        String codeText,
        String label,
        String rateText,
        String glAccountText,
        String ratioText,
        String entityCode,
        String activeText,
        String titleText,
        String statusLabel) {}
