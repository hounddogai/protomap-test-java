package com.acme.finance.regreport.filing.reservation;

/** How screens and exports show a filing milestone. */
public record FilingMilestoneView(
        String code,
        String title,
        String principal,
        String quantityText,
        String timezone,
        String fxRate,
        String reviewerText,
        String valueDate,
        String statusLabel) {}
