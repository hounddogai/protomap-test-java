package com.acme.finance.credit.creditline.lineplan;

/** How screens and exports show a credit line assignment. */
public record CreditLineAssignmentView(
        String code,
        String title,
        String floorValueText,
        String threshold,
        String reviewer,
        String expiresAt,
        String statusLabel) {}
