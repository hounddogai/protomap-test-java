package com.acme.finance.leasing.rightofuse.snapshot;

/** How screens and exports show a right of use target. */
public record RightOfUseTargetView(
        String code,
        String nameText,
        String margin,
        String timezone,
        String graceDays,
        String contactEmailText,
        String updatedAtText,
        String ledgerCode,
        String active,
        String statusLabel) {}
