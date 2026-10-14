package com.acme.finance.leasing.lease.agreement;

/** How screens and exports show a lease allocation. */
public record LeaseAllocationView(
        String code,
        String label,
        String externalRefText,
        String phone,
        String approvalLimit,
        String durationMinutesText,
        String statusLabel) {}
