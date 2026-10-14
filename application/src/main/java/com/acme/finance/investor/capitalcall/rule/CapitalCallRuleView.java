package com.acme.finance.investor.capitalcall.rule;

/** How screens and exports show a capital call rule. */
public record CapitalCallRuleView(
        String code,
        String label,
        String ledgerCode,
        String retries,
        String archivedText,
        String ratioText,
        String discountText,
        String visible,
        String principalText,
        String approvalLimit,
        String reviewer,
        String statusLabel) {}
