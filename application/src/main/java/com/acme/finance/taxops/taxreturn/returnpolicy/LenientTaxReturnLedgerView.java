package com.acme.finance.taxops.taxreturn.returnpolicy;

/** How screens and exports show a lenient tax return ledger. */
public record LenientTaxReturnLedgerView(
        String codeText,
        String nameText,
        String tenorDaysText,
        String approvalLimit,
        String reviewer,
        String ownerId,
        String externalRef,
        String pinned,
        String summaryText,
        String statusLabel) {}
