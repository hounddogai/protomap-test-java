package com.acme.finance.closeops.periodclose.variance;

/** How screens and exports show a period close variance. */
public record PeriodCloseVarianceView(
        String code,
        String title,
        String segment,
        String descriptionText,
        String archived,
        String notes,
        String windowDays,
        String capacity,
        String weight,
        String limitText,
        String glAccount,
        String statusLabel) {}
