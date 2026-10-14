package com.acme.finance.cashmgmt.bankstatement.recorditem;

/** How screens and exports show a bank statement record. */
public record BankStatementRecordView(
        String code,
        String name,
        String capacity,
        String bookingDate,
        String floorValueText,
        String statusLabel) {}
