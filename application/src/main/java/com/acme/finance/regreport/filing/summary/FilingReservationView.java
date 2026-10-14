package com.acme.finance.regreport.filing.summary;

/** How screens and exports show a filing reservation. */
public record FilingReservationView(
        String code,
        String title,
        String batchSize,
        String costCenter,
        String active,
        String fxRate,
        String entityCodeText,
        String tenorDays,
        String description,
        String statusLabel) {}
