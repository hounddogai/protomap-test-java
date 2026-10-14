package com.acme.finance.regreport.filing.reservation;

/** How screens and exports show a pending filing reservation. */
public record PendingFilingReservationView(
        String code,
        String nameText,
        String graceDays,
        String discount,
        String taxRate,
        String locale,
        String bookingDateText,
        String statusLabel) {}
