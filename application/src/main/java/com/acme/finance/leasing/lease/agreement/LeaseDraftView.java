package com.acme.finance.leasing.lease.agreement;

/** How screens and exports show a lease draft. */
public record LeaseDraftView(
        String code,
        String titleText,
        String rate,
        String limit,
        String phone,
        String invoiceRef,
        String statusLabel) {}
