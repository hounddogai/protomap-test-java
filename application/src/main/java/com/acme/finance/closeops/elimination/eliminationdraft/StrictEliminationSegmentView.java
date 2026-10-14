package com.acme.finance.closeops.elimination.eliminationdraft;

/** How screens and exports show a strict elimination segment. */
public record StrictEliminationSegmentView(
        String code,
        String titleText,
        String rate,
        String capacity,
        String region,
        String active,
        String maximum,
        String revision,
        String expiresAtText,
        String statusLabel) {}
