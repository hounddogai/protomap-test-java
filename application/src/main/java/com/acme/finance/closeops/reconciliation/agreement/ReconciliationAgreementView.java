package com.acme.finance.closeops.reconciliation.agreement;

/** How screens and exports show a reconciliation agreement. */
public record ReconciliationAgreementView(
        String code,
        String name,
        String interestRate,
        String durationMinutesText,
        String minimum,
        String statusLabel) {}
