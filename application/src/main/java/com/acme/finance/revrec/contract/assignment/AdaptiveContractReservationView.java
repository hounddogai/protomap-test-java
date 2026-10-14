package com.acme.finance.revrec.contract.assignment;

/** How screens and exports show a adaptive contract reservation. */
public record AdaptiveContractReservationView(
        String code,
        String label,
        String countryText,
        String amount,
        String tenorDays,
        String bookingDateText,
        String statusLabel) {}
