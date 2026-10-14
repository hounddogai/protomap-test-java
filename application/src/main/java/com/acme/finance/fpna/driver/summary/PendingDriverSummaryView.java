package com.acme.finance.fpna.driver.summary;

/** How screens and exports show a pending driver summary. */
public record PendingDriverSummaryView(
        String code,
        String name,
        String graceDays,
        String rate,
        String currency,
        String statusLabel) {}
