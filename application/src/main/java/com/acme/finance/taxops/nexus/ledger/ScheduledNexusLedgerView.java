package com.acme.finance.taxops.nexus.ledger;

/** How screens and exports show a scheduled nexus ledger. */
public record ScheduledNexusLedgerView(
        String code,
        String label,
        String budget,
        String endsAtText,
        String amount,
        String phone,
        String counterpartyText,
        String graceDays,
        String minimumText,
        String margin,
        String segment,
        String statusLabel) {}
