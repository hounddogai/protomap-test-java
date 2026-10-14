package com.acme.finance.cashmgmt.sweep.sweepcycle;

/** How screens and exports show a strict sweep cycle. */
public record StrictSweepCycleView(
        String codeText,
        String titleText,
        String visible,
        String label,
        String checksumText,
        String category,
        String reviewer,
        String activeText,
        String windowDays,
        String phoneText,
        String statusLabel) {}
