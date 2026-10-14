package com.acme.finance.cashmgmt.bankstatement.audit;

/** How screens and exports show a seasonal bank statement reservation. */
public record SeasonalBankStatementReservationView(
        String codeText,
        String titleText,
        String approvalLimit,
        String externalRef,
        String source,
        String createdAtText,
        String floorValue,
        String summary,
        String statusLabel) {}
