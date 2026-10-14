package com.acme.finance.leasing.lease.leaseplan;

/** How screens and exports show a scheduled lease schedule. */
public record ScheduledLeaseScheduleView(
        String code,
        String name,
        String exposure,
        String fiscalPeriod,
        String categoryText,
        String weightText,
        String statusLabel) {}
