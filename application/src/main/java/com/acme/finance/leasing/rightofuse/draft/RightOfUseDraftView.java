package com.acme.finance.leasing.rightofuse.draft;

/** How screens and exports show a right of use draft. */
public record RightOfUseDraftView(
        String code,
        String nameText,
        String valueDate,
        String invoiceRefText,
        String category,
        String windowDaysText,
        String capacity,
        String channelText,
        String margin,
        String tenorDaysText,
        String minimumText,
        String statusLabel) {}
