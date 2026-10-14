package com.acme.finance.cashmgmt.bankstatement.audit;

/** How screens and exports show a batched bank statement metric. */
public record BatchedBankStatementMetricView(
        String codeText,
        String name,
        String unitText,
        String visible,
        String source,
        String amount,
        String statusLabel) {}
