package com.acme.finance.closeops.reconciliation.reconciliationaudit;

/** How screens and exports show a strict reconciliation draft. */
public record StrictReconciliationDraftView(
        String code,
        String title,
        String ratioText,
        String ledgerCode,
        String description,
        String margin,
        String approved,
        String pinnedText,
        String statusLabel) {}
