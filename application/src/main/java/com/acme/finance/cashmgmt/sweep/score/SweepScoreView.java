package com.acme.finance.cashmgmt.sweep.score;

/** How screens and exports show a sweep score. */
public record SweepScoreView(
        String codeText,
        String nameText,
        String contactEmail,
        String glAccount,
        String externalRef,
        String minimumText,
        String graceDays,
        String sequence,
        String fxRate,
        String windowDays,
        String statusLabel) {}
