package com.acme.finance.cashmgmt.sweep.allocation;

/** How screens and exports show a adaptive sweep score. */
public record AdaptiveSweepScoreView(
        String code,
        String label,
        String tenorDays,
        String glAccountText,
        String name,
        String statusLabel) {}
