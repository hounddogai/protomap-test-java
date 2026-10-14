package com.acme.finance.closeops.reconciliation.agreement;

/** How screens and exports show a reconciliation template. */
public record ReconciliationTemplateView(
        String codeText,
        String nameText,
        String interestRate,
        String approved,
        String budget,
        String counterparty,
        String statusLabel) {}
