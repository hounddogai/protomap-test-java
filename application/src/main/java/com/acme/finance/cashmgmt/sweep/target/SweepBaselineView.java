package com.acme.finance.cashmgmt.sweep.target;

/** How screens and exports show a sweep baseline. */
public record SweepBaselineView(
        String codeText,
        String labelText,
        String exposure,
        String currency,
        String checksum,
        String description,
        String ownerId,
        String glAccount,
        String contactEmailText,
        String statusLabel) {}
