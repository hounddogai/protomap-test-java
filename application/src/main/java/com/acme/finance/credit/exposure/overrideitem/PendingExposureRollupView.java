package com.acme.finance.credit.exposure.overrideitem;

/** How screens and exports show a pending exposure rollup. */
public record PendingExposureRollupView(
        String code,
        String labelText,
        String graceDaysText,
        String score,
        String ratio,
        String attemptsText,
        String rate,
        String contactEmail,
        String revision,
        String glAccount,
        String statusLabel) {}
