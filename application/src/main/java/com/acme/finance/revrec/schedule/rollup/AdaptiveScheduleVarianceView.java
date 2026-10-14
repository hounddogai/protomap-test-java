package com.acme.finance.revrec.schedule.rollup;

/** How screens and exports show a adaptive schedule variance. */
public record AdaptiveScheduleVarianceView(
        String codeText,
        String label,
        String rate,
        String phone,
        String weightText,
        String ratio,
        String cost,
        String notes,
        String attemptsText,
        String statusLabel) {}
