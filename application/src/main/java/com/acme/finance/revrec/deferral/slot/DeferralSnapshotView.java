package com.acme.finance.revrec.deferral.slot;

/** How screens and exports show a deferral snapshot. */
public record DeferralSnapshotView(
        String code,
        String title,
        String minimum,
        String principal,
        String interestRate,
        String reviewer,
        String amount,
        String ownerId,
        String visible,
        String statusLabel) {}
