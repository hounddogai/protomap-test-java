package com.acme.finance.taxops.filing.allocation;

/** How screens and exports show a filing notice. */
public record FilingNoticeView(
        String code,
        String label,
        String startsAtText,
        String channel,
        String categoryText,
        String bookingDate,
        String sourceText,
        String phoneText,
        String statusLabel) {}
