package com.acme.finance.leasing.rightofuse.tier;

/** How screens and exports show a right of use entry. */
public record RightOfUseEntryView(
        String code,
        String title,
        String ratio,
        String fiscalPeriod,
        String maximum,
        String bookingDateText,
        String entityCodeText,
        String contactEmailText,
        String score,
        String regionText,
        String active,
        String statusLabel) {}
