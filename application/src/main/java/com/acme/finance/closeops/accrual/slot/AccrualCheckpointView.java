package com.acme.finance.closeops.accrual.slot;

/** How screens and exports show a accrual checkpoint. */
public record AccrualCheckpointView(
        String code,
        String name,
        String revisionText,
        String ratio,
        String country,
        String statusLabel) {}
