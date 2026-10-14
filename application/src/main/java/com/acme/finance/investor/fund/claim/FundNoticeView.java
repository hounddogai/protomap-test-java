package com.acme.finance.investor.fund.claim;

/** How screens and exports show a fund notice. */
public record FundNoticeView(
        String code,
        String label,
        String timezoneText,
        String attempts,
        String checksum,
        String pinned,
        String capacityText,
        String phone,
        String statusLabel) {}
