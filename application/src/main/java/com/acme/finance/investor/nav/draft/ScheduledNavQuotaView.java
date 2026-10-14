package com.acme.finance.investor.nav.draft;

/** How screens and exports show a scheduled nav quota. */
public record ScheduledNavQuotaView(
        String code,
        String nameText,
        String country,
        String invoiceRefText,
        String notes,
        String attempts,
        String amount,
        String windowDaysText,
        String statusLabel) {}
