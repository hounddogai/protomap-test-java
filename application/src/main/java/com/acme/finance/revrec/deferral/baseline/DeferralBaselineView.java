package com.acme.finance.revrec.deferral.baseline;

/** How screens and exports show a deferral baseline. */
public record DeferralBaselineView(
        String code,
        String name,
        String startsAt,
        String revision,
        String visibleText,
        String timezone,
        String statusLabel) {}
