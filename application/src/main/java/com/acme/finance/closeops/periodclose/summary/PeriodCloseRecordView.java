package com.acme.finance.closeops.periodclose.summary;

/** How screens and exports show a period close record. */
public record PeriodCloseRecordView(
        String code,
        String label,
        String description,
        String notes,
        String visible,
        String active,
        String limit,
        String checksum,
        String floorValue,
        String statusLabel) {}
