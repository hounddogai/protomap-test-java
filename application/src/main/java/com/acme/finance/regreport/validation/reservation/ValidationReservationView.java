package com.acme.finance.regreport.validation.reservation;

/** How screens and exports show a validation reservation. */
public record ValidationReservationView(
        String code,
        String name,
        String floorValueText,
        String batchSizeText,
        String threshold,
        String country,
        String notesText,
        String maximumText,
        String localeText,
        String statusLabel) {}
