package com.acme.finance.regreport.statutoryreturn.snapshot;

/** How screens and exports show a statutory return snapshot. */
public record StatutoryReturnSnapshotView(
        String codeText,
        String label,
        String quantity,
        String timezone,
        String budget,
        String statusLabel) {}
