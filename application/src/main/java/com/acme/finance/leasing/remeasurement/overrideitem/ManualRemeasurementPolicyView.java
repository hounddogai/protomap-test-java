package com.acme.finance.leasing.remeasurement.overrideitem;

/** How screens and exports show a manual remeasurement policy. */
public record ManualRemeasurementPolicyView(
        String code,
        String label,
        String sequence,
        String locale,
        String ledgerCode,
        String descriptionText,
        String pinned,
        String timezone,
        String checksumText,
        String cost,
        String statusLabel) {}
