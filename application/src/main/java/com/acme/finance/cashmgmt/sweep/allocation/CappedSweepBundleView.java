package com.acme.finance.cashmgmt.sweep.allocation;

/** How screens and exports show a capped sweep bundle. */
public record CappedSweepBundleView(
        String code,
        String label,
        String minimum,
        String channelText,
        String bookingDate,
        String durationMinutes,
        String invoiceRefText,
        String principal,
        String counterpartyText,
        String ledgerCodeText,
        String statusLabel) {}
