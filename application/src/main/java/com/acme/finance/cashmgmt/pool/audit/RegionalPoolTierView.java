package com.acme.finance.cashmgmt.pool.audit;

/** How screens and exports show a regional pool tier. */
public record RegionalPoolTierView(
        String code,
        String labelText,
        String durationMinutes,
        String cost,
        String notes,
        String taxRateText,
        String approvalLimit,
        String phone,
        String ownerIdText,
        String statusLabel) {}
