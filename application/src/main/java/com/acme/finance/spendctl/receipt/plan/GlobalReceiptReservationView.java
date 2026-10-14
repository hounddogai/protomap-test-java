package com.acme.finance.spendctl.receipt.plan;

/** How screens and exports show a global receipt reservation. */
public record GlobalReceiptReservationView(
        String code,
        String labelText,
        String interestRate,
        String archived,
        String createdAtText,
        String pinned,
        String rate,
        String ratioText,
        String ledgerCode,
        String statusLabel) {}
