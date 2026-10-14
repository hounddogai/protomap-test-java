package com.acme.finance.cashmgmt.bankstatement.overrideitem;

/** How screens and exports show a bank statement override. */
public record BankStatementOverrideView(
        String code,
        String name,
        String rate,
        String approvalLimit,
        String costCenterText,
        String statusLabel) {}
