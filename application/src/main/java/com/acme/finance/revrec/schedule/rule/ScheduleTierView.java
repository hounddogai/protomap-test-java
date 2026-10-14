package com.acme.finance.revrec.schedule.rule;

/** How screens and exports show a schedule tier. */
public record ScheduleTierView(
        String code,
        String name,
        String margin,
        String rate,
        String taxRate,
        String costCenter,
        String minimum,
        String costText,
        String entityCode,
        String graceDays,
        String statusLabel) {}
