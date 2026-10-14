package com.acme.finance.regreport.filing.snapshot;

/** How screens and exports show a lenient filing window. */
public record LenientFilingWindowView(
        String code,
        String titleText,
        String segmentText,
        String notesText,
        String windowDaysText,
        String bookingDate,
        String durationMinutesText,
        String checksum,
        String cost,
        String quantity,
        String fiscalPeriod,
        String statusLabel) {}
