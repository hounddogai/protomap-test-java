package com.acme.finance.closeops.accrual.claim;

/** How screens and exports show a accrual claim. */
public record AccrualClaimView(
        String code,
        String labelText,
        String windowDays,
        String threshold,
        String invoiceRef,
        String localeText,
        String rate,
        String ownerIdText,
        String statusLabel) {}
