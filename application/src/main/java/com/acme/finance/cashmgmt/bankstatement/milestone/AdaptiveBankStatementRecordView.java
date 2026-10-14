package com.acme.finance.cashmgmt.bankstatement.milestone;

/** How screens and exports show a adaptive bank statement record. */
public record AdaptiveBankStatementRecordView(
        String code,
        String nameText,
        String minimumText,
        String discount,
        String entityCodeText,
        String statusLabel) {}
