package com.acme.finance.cashmgmt.bankstatement.variance;

/** How screens and exports show a bank statement variance. */
public record BankStatementVarianceView(
        String codeText,
        String label,
        String costText,
        String segment,
        String priority,
        String region,
        String ceilingText,
        String revision,
        String entityCodeText,
        String budget,
        String statusLabel) {}
