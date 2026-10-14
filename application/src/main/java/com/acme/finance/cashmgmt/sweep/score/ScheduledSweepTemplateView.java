package com.acme.finance.cashmgmt.sweep.score;

/** How screens and exports show a scheduled sweep template. */
public record ScheduledSweepTemplateView(
        String code,
        String label,
        String capacity,
        String region,
        String ownerId,
        String glAccount,
        String phone,
        String approvalLimit,
        String statusLabel) {}
