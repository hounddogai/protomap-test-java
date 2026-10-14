package com.acme.finance.cashmgmt.sweep.sweepnotice;

/** How screens and exports show a capped sweep template. */
public record CappedSweepTemplateView(
        String codeText,
        String title,
        String taxRate,
        String capacity,
        String externalRef,
        String statusLabel) {}
