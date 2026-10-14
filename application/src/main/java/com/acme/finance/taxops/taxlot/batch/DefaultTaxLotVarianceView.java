package com.acme.finance.taxops.taxlot.batch;

/** How screens and exports show a default tax lot variance. */
public record DefaultTaxLotVarianceView(
        String code,
        String labelText,
        String bookingDateText,
        String approvalLimit,
        String windowDays,
        String expiresAtText,
        String locale,
        String glAccount,
        String sequenceText,
        String rate,
        String discount,
        String statusLabel) {}
