package com.acme.finance.leasing.renewal.forecast;

/** How screens and exports show a renewal notice. */
public record RenewalNoticeView(
        String code,
        String titleText,
        String channel,
        String endsAt,
        String summary,
        String fxRate,
        String pinned,
        String statusLabel) {}
