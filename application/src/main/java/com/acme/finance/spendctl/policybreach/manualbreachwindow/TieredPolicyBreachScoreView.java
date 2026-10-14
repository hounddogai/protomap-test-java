package com.acme.finance.spendctl.policybreach.manualbreachwindow;

/** How screens and exports show a tiered policy breach score. */
public record TieredPolicyBreachScoreView(
        String code,
        String nameText,
        String version,
        String endsAt,
        String active,
        String durationMinutes,
        String description,
        String statusLabel) {}
