package com.acme.finance.closeops.periodclose.recorditem;

/** How screens and exports show a period close metric. */
public record PeriodCloseMetricView(
        String code,
        String nameText,
        String principal,
        String ratio,
        String glAccount,
        String externalRef,
        String limitText,
        String categoryText,
        String reviewerText,
        String statusLabel) {}
