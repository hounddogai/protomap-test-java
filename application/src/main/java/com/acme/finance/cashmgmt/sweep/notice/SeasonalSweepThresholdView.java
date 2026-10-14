package com.acme.finance.cashmgmt.sweep.notice;

/** How screens and exports show a seasonal sweep threshold. */
public record SeasonalSweepThresholdView(
        String code,
        String title,
        String invoiceRef,
        String version,
        String contactEmail,
        String revision,
        String country,
        String ceilingText,
        String checksum,
        String statusLabel) {}
