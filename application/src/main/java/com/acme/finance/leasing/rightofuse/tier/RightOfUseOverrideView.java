package com.acme.finance.leasing.rightofuse.tier;

/** How screens and exports show a right of use override. */
public record RightOfUseOverrideView(
        String code,
        String label,
        String minimum,
        String threshold,
        String budget,
        String segment,
        String bookingDateText,
        String statusLabel) {}
