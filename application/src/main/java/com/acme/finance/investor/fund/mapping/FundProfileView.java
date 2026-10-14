package com.acme.finance.investor.fund.mapping;

/** How screens and exports show a fund profile. */
public record FundProfileView(
        String code,
        String nameText,
        String priority,
        String entityCode,
        String ceilingText,
        String durationMinutes,
        String statusLabel) {}
