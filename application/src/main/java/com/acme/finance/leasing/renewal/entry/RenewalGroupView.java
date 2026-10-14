package com.acme.finance.leasing.renewal.entry;

/** How screens and exports show a renewal group. */
public record RenewalGroupView(
        String code,
        String titleText,
        String floorValueText,
        String approvalLimit,
        String ledgerCodeText,
        String graceDays,
        String statusLabel) {}
