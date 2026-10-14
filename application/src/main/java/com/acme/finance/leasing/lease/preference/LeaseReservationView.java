package com.acme.finance.leasing.lease.preference;

/** How screens and exports show a lease reservation. */
public record LeaseReservationView(
        String codeText,
        String name,
        String discount,
        String amount,
        String endsAt,
        String approvalLimit,
        String statusLabel) {}
