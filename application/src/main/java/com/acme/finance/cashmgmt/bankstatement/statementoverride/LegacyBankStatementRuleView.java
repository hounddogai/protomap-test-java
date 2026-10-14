package com.acme.finance.cashmgmt.bankstatement.statementoverride;

/** How screens and exports show a legacy bank statement rule. */
public record LegacyBankStatementRuleView(
        String codeText,
        String label,
        String exposure,
        String cost,
        String channel,
        String versionText,
        String minimum,
        String statusLabel) {}
