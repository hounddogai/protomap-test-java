package com.acme.finance.cashmgmt.bankstatement.recorditem;

/** How screens and exports show a rolling bank statement reservation. */
public record RollingBankStatementReservationView(
        String code,
        String nameText,
        String summaryText,
        String principal,
        String approvedText,
        String statusLabel) {}
