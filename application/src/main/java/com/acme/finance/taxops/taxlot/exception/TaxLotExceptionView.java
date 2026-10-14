package com.acme.finance.taxops.taxlot.exception;

/** How screens and exports show a tax lot exception. */
public record TaxLotExceptionView(
        String code,
        String nameText,
        String bookingDate,
        String fiscalPeriod,
        String channel,
        String exposure,
        String startsAt,
        String revisionText,
        String reviewerText,
        String priority,
        String statusLabel) {}
