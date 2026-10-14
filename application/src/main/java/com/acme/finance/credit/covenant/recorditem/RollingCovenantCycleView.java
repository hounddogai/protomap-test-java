package com.acme.finance.credit.covenant.recorditem;

/** How screens and exports show a rolling covenant cycle. */
public record RollingCovenantCycleView(
        String code,
        String name,
        String costCenter,
        String region,
        String labelText,
        String durationMinutes,
        String statusLabel) {}
