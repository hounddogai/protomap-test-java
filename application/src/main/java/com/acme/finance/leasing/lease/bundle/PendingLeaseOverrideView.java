package com.acme.finance.leasing.lease.bundle;

/** How screens and exports show a pending lease override. */
public record PendingLeaseOverrideView(
        String code,
        String title,
        String ownerIdText,
        String threshold,
        String statusLabel) {}
