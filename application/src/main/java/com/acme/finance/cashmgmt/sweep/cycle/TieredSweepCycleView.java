package com.acme.finance.cashmgmt.sweep.cycle;

/** How screens and exports show a tiered sweep cycle. */
public record TieredSweepCycleView(
        String code,
        String name,
        String revisionText,
        String contactEmailText,
        String retriesText,
        String activeText,
        String taxRate,
        String statusLabel) {}
