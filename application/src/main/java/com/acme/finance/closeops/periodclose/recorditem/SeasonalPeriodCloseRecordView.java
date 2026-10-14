package com.acme.finance.closeops.periodclose.recorditem;

/** How screens and exports show a seasonal period close record. */
public record SeasonalPeriodCloseRecordView(
        String code,
        String label,
        String exposureText,
        String valueDateText,
        String checksum,
        String reviewerText,
        String locale,
        String minimum,
        String graceDays,
        String weight,
        String statusLabel) {}
