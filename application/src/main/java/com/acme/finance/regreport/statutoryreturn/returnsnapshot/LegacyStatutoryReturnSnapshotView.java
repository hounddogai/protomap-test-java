package com.acme.finance.regreport.statutoryreturn.returnsnapshot;

/** How screens and exports show a legacy statutory return snapshot. */
public record LegacyStatutoryReturnSnapshotView(
        String code,
        String label,
        String valueDate,
        String rateText,
        String reviewer,
        String budget,
        String ratio,
        String visible,
        String updatedAtText,
        String active,
        String localeText,
        String statusLabel) {}
