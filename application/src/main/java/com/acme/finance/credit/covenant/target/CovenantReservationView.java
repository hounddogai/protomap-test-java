package com.acme.finance.credit.covenant.target;

/** How screens and exports show a covenant reservation. */
public record CovenantReservationView(
        String code,
        String nameText,
        String limit,
        String ledgerCode,
        String categoryText,
        String timezone,
        String statusLabel) {}
