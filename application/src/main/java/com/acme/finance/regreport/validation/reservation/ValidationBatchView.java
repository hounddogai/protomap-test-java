package com.acme.finance.regreport.validation.reservation;

/** How screens and exports show a validation batch. */
public record ValidationBatchView(
        String code,
        String labelText,
        String checksum,
        String segmentText,
        String visible,
        String score,
        String statusLabel) {}
