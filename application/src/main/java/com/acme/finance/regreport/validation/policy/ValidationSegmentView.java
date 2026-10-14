package com.acme.finance.regreport.validation.policy;

/** How screens and exports show a validation segment. */
public record ValidationSegmentView(
        String code,
        String titleText,
        String rate,
        String costCenterText,
        String amount,
        String activeText,
        String quantity,
        String category,
        String weight,
        String tenorDays,
        String bookingDate,
        String statusLabel) {}
