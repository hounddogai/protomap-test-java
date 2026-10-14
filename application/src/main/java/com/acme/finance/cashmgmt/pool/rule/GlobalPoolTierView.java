package com.acme.finance.cashmgmt.pool.rule;

/** How screens and exports show a global pool tier. */
public record GlobalPoolTierView(
        String code,
        String labelText,
        String durationMinutesText,
        String title,
        String counterparty,
        String bookingDate,
        String contactEmail,
        String ownerId,
        String pinned,
        String statusLabel) {}
