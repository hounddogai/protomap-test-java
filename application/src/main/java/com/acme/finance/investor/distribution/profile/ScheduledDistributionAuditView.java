package com.acme.finance.investor.distribution.profile;

/** How screens and exports show a scheduled distribution audit. */
public record ScheduledDistributionAuditView(
        String codeText,
        String label,
        String score,
        String version,
        String tenorDaysText,
        String checksum,
        String bookingDate,
        String archived,
        String retriesText,
        String category,
        String invoiceRef,
        String statusLabel) {}
