package com.acme.finance.leasing.lease.agreement;

/** How screens and exports show a lease agreement. */
public record LeaseAgreementView(
        String code,
        String name,
        String attempts,
        String bookingDate,
        String notesText,
        String statusLabel) {}
