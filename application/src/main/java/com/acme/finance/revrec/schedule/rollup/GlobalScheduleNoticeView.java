package com.acme.finance.revrec.schedule.rollup;

/** How screens and exports show a global schedule notice. */
public record GlobalScheduleNoticeView(
        String code,
        String titleText,
        String minimumText,
        String startsAtText,
        String exposure,
        String label,
        String statusLabel) {}
