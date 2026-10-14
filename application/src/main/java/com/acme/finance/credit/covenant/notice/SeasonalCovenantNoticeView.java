package com.acme.finance.credit.covenant.notice;

/** How screens and exports show a seasonal covenant notice. */
public record SeasonalCovenantNoticeView(
        String codeText,
        String name,
        String durationMinutesText,
        String rate,
        String bookingDate,
        String statusLabel) {}
