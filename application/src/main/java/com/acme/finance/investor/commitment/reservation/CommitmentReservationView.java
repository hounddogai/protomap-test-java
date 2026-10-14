package com.acme.finance.investor.commitment.reservation;

/** How screens and exports show a commitment reservation. */
public record CommitmentReservationView(
        String code,
        String titleText,
        String maximum,
        String limit,
        String discount,
        String revision,
        String active,
        String statusLabel) {}
