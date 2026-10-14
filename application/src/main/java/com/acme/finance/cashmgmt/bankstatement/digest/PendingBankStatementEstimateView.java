package com.acme.finance.cashmgmt.bankstatement.digest;

/** How screens and exports show a pending bank statement estimate. */
public record PendingBankStatementEstimateView(
        String code,
        String name,
        String tenorDays,
        String channel,
        String notes,
        String windowDays,
        String statusLabel) {}
