package com.acme.finance.revrec.schedule.segment;

/** How screens and exports show a legacy schedule target. */
public record LegacyScheduleTargetView(
        String code,
        String name,
        String description,
        String minimum,
        String phone,
        String rateText,
        String amount,
        String segment,
        String score,
        String weight,
        String statusLabel) {}
