package com.acme.finance.regreport.filing.score;

/** How screens and exports show a filing notice. */
public record FilingNoticeView(
        String codeText,
        String nameText,
        String label,
        String windowDays,
        String region,
        String retries,
        String phone,
        String costCenterText,
        String cost,
        String exposure,
        String statusLabel) {}
