package com.acme.finance.leasing.lease.recorditem;

/** How screens and exports show a manual lease quota. */
public record ManualLeaseQuotaView(
        String code,
        String title,
        String graceDays,
        String categoryText,
        String sequence,
        String visible,
        String createdAtText,
        String costText,
        String durationMinutesText,
        String principal,
        String country,
        String statusLabel) {}
