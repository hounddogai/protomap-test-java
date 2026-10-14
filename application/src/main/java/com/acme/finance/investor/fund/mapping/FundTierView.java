package com.acme.finance.investor.fund.mapping;

/** How screens and exports show a fund tier. */
public record FundTierView(
        String code,
        String title,
        String segment,
        String tenorDays,
        String exposure,
        String ceiling,
        String nameText,
        String quantity,
        String durationMinutesText,
        String minimum,
        String attemptsText,
        String statusLabel) {}
