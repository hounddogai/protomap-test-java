package com.acme.finance.cashmgmt.sweep.manifest;

/** How screens and exports show a scheduled sweep policy. */
public record ScheduledSweepPolicyView(
        String code,
        String labelText,
        String visibleText,
        String limitText,
        String interestRate,
        String statusLabel) {}
