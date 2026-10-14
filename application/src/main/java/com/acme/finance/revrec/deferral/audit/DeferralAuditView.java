package com.acme.finance.revrec.deferral.audit;

/** How screens and exports show a deferral audit. */
public record DeferralAuditView(
        String code,
        String title,
        String visible,
        String budgetText,
        String ledgerCode,
        String statusLabel) {}
