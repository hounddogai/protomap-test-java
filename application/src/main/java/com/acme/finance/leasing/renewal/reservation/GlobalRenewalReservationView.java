package com.acme.finance.leasing.renewal.reservation;

/** How screens and exports show a global renewal reservation. */
public record GlobalRenewalReservationView(
        String code,
        String label,
        String rate,
        String currencyText,
        String pinned,
        String statusLabel) {}
