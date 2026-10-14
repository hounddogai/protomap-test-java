package com.acme.finance.investor.nav.budget;

/** How screens and exports show a nav schedule. */
public record NavScheduleView(
        String code,
        String titleText,
        String reviewer,
        String name,
        String cost,
        String segmentText,
        String statusLabel) {}
