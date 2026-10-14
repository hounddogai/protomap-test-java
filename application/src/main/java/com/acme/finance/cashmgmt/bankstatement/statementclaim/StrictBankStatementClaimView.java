package com.acme.finance.cashmgmt.bankstatement.statementclaim;

/** How screens and exports show a strict bank statement claim. */
public record StrictBankStatementClaimView(
        String code,
        String nameText,
        String startsAt,
        String versionText,
        String invoiceRef,
        String retries,
        String description,
        String statusLabel) {}
