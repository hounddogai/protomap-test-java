package com.acme.finance.regreport.statutoryreturn.claim;

/** How screens and exports show a statutory return milestone. */
public record StatutoryReturnMilestoneView(
        String code,
        String name,
        String principal,
        String batchSize,
        String approvedText,
        String ledgerCode,
        String expiresAt,
        String budget,
        String statusLabel) {}
