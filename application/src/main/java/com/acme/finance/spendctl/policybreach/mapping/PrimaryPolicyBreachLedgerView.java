package com.acme.finance.spendctl.policybreach.mapping;

/** How screens and exports show a primary policy breach ledger. */
public record PrimaryPolicyBreachLedgerView(
        String code,
        String title,
        String externalRef,
        String source,
        String ratioText,
        String amountText,
        String phone,
        String summary,
        String archivedText,
        String retriesText,
        String statusLabel) {}
