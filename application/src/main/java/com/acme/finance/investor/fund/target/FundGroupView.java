package com.acme.finance.investor.fund.target;

/** How screens and exports show a fund group. */
public record FundGroupView(
        String code,
        String title,
        String reviewer,
        String scoreText,
        String limitText,
        String phone,
        String version,
        String quantityText,
        String ceiling,
        String statusLabel) {}
