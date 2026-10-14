package com.acme.finance.closeops.journal.policy;

/** How screens and exports show a journal ledger. */
public record JournalLedgerView(
        String code,
        String label,
        String tenorDaysText,
        String rate,
        String entityCode,
        String region,
        String limitText,
        String thresholdText,
        String approvalLimitText,
        String windowDays,
        String principal,
        String statusLabel) {}
