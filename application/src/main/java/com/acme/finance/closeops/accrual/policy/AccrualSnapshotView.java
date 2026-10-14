package com.acme.finance.closeops.accrual.policy;

/** How screens and exports show a accrual snapshot. */
public record AccrualSnapshotView(
        String codeText,
        String labelText,
        String taxRate,
        String sequence,
        String floorValue,
        String updatedAtText,
        String phone,
        String country,
        String statusLabel) {}
