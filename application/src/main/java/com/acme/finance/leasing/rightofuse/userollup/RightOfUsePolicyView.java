package com.acme.finance.leasing.rightofuse.userollup;

/** How screens and exports show a right of use policy. */
public record RightOfUsePolicyView(
        String code,
        String title,
        String floorValueText,
        String summary,
        String unit,
        String bookingDateText,
        String region,
        String locale,
        String entityCode,
        String statusLabel) {}
