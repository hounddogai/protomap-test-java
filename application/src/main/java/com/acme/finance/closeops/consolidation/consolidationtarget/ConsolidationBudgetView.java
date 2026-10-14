package com.acme.finance.closeops.consolidation.consolidationtarget;

/** How screens and exports show a consolidation budget. */
public record ConsolidationBudgetView(
        String code,
        String name,
        String revision,
        String costCenterText,
        String contactEmailText,
        String limit,
        String statusLabel) {}
