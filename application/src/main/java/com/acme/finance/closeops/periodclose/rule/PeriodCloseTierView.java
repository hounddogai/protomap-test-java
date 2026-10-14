package com.acme.finance.closeops.periodclose.rule;

/** How screens and exports show a period close tier. */
public record PeriodCloseTierView(
        String code,
        String titleText,
        String notes,
        String glAccount,
        String unitText,
        String endsAt,
        String statusLabel) {}
