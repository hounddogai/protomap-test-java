package com.acme.finance.closeops.periodclose.tier;

/** How screens and exports show a manual period close tier. */
public record ManualPeriodCloseTierView(
        String code,
        String name,
        String weight,
        String batchSizeText,
        String createdAt,
        String windowDays,
        String versionText,
        String cost,
        String threshold,
        String statusLabel) {}
