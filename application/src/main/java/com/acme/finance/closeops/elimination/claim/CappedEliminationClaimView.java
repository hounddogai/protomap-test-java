package com.acme.finance.closeops.elimination.claim;

/** How screens and exports show a capped elimination claim. */
public record CappedEliminationClaimView(
        String code,
        String titleText,
        String archived,
        String externalRef,
        String revision,
        String contactEmailText,
        String invoiceRef,
        String reviewer,
        String statusLabel) {}
