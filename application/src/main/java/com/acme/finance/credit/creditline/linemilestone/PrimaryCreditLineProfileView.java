package com.acme.finance.credit.creditline.linemilestone;

/** How screens and exports show a primary credit line profile. */
public record PrimaryCreditLineProfileView(
        String code,
        String name,
        String valueDate,
        String fiscalPeriod,
        String reviewer,
        String label,
        String floorValue,
        String statusLabel) {}
