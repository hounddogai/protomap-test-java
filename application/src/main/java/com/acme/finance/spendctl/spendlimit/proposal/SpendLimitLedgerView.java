package com.acme.finance.spendctl.spendlimit.proposal;

/** How screens and exports show a spend limit ledger. */
public record SpendLimitLedgerView(
        String code,
        String label,
        String invoiceRef,
        String valueDate,
        String visible,
        String costCenterText,
        String quantity,
        String costText,
        String sourceText,
        String priority,
        String discount,
        String statusLabel) {}
