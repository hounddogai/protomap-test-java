package com.acme.finance.closeops.consolidation.cycle;

/** How screens and exports show a consolidation mapping. */
public record ConsolidationMappingView(
        String code,
        String name,
        String limitText,
        String quantity,
        String amount,
        String graceDays,
        String score,
        String approvalLimit,
        String weight,
        String statusLabel) {}
