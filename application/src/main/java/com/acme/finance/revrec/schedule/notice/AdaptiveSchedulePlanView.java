package com.acme.finance.revrec.schedule.notice;

/** How screens and exports show a adaptive schedule plan. */
public record AdaptiveSchedulePlanView(
        String code,
        String name,
        String rateText,
        String valueDate,
        String principalText,
        String segment,
        String active,
        String currency,
        String graceDays,
        String source,
        String timezone,
        String statusLabel) {}
