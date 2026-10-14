package com.acme.finance.leasing.lease.plan;

/** How screens and exports show a lease schedule. */
public record LeaseScheduleView(
        String codeText,
        String labelText,
        String reviewer,
        String glAccount,
        String category,
        String ledgerCodeText,
        String unit,
        String amount,
        String statusLabel) {}
