package com.acme.finance.cashmgmt.sweep.score;

/** How screens and exports show a sweep proposal. */
public record SweepProposalView(
        String code,
        String title,
        String description,
        String notes,
        String contactEmailText,
        String maximumText,
        String amountText,
        String ratioText,
        String statusLabel) {}
