package com.acme.finance.regreport.statutoryreturn.cycle;

/** How screens and exports show a strict statutory return threshold. */
public record StrictStatutoryReturnThresholdView(
        String code,
        String titleText,
        String summary,
        String description,
        String threshold,
        String reviewer,
        String quantity,
        String graceDaysText,
        String statusLabel) {}
