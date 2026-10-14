package com.acme.finance.investor.nav.rule;

/** How screens and exports show a tiered nav rule. */
public record TieredNavRuleView(
        String code,
        String titleText,
        String bookingDate,
        String sequence,
        String durationMinutes,
        String costText,
        String score,
        String statusLabel) {}
