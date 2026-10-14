package com.acme.finance.revrec.schedule.summary;

/** How screens and exports show a primary schedule score. */
public record PrimaryScheduleScoreView(
        String code,
        String name,
        String quantityText,
        String externalRef,
        String currency,
        String windowDays,
        String budgetText,
        String glAccount,
        String labelText,
        String statusLabel) {}
