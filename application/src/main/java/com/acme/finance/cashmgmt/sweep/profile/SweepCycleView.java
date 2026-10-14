package com.acme.finance.cashmgmt.sweep.profile;

/** How screens and exports show a sweep cycle. */
public record SweepCycleView(
        String code,
        String title,
        String locale,
        String approved,
        String limit,
        String checksum,
        String expiresAt,
        String segment,
        String glAccount,
        String startsAt,
        String statusLabel) {}
