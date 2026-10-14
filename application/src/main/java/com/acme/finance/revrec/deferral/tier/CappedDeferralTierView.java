package com.acme.finance.revrec.deferral.tier;

/** How screens and exports show a capped deferral tier. */
public record CappedDeferralTierView(
        String code,
        String label,
        String cost,
        String externalRef,
        String pinned,
        String statusLabel) {}
