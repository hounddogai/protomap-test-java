package com.acme.finance.cashmgmt.bankstatement.audit;

/** How screens and exports show a manual bank statement group. */
public record ManualBankStatementGroupView(
        String codeText,
        String nameText,
        String pinned,
        String valueDateText,
        String windowDaysText,
        String ratio,
        String statusLabel) {}
