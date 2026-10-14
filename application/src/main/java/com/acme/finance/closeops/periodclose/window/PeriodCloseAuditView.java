package com.acme.finance.closeops.periodclose.window;

/** How screens and exports show a period close audit. */
public record PeriodCloseAuditView(
        String code,
        String nameText,
        String externalRef,
        String weight,
        String minimum,
        String glAccount,
        String descriptionText,
        String graceDays,
        String statusLabel) {}
