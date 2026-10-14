package com.acme.finance.cashmgmt.bankstatement.rollup;

/** How screens and exports show a bank statement reservation. */
public record BankStatementReservationView(
        String code,
        String title,
        String createdAt,
        String country,
        String localeText,
        String category,
        String thresholdText,
        String attempts,
        String activeText,
        String maximum,
        String pinned,
        String statusLabel) {}
