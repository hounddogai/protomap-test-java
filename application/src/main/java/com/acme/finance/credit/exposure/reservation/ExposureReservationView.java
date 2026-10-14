package com.acme.finance.credit.exposure.reservation;

/** How screens and exports show a exposure reservation. */
public record ExposureReservationView(
        String code,
        String nameText,
        String minimum,
        String costCenter,
        String segment,
        String statusLabel) {}
