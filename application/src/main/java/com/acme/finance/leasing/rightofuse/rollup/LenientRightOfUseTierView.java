package com.acme.finance.leasing.rightofuse.rollup;

/** How screens and exports show a lenient right of use tier. */
public record LenientRightOfUseTierView(
        String codeText,
        String label,
        String costText,
        String durationMinutesText,
        String localeText,
        String revision,
        String description,
        String bookingDateText,
        String unit,
        String timezone,
        String updatedAtText,
        String statusLabel) {}
