package com.acme.finance.taxops.taxlot.schedule;

/** How screens and exports show a tax lot schedule. */
public record TaxLotScheduleView(
        String code,
        String label,
        String rate,
        String country,
        String active,
        String limit,
        String discount,
        String locale,
        String statusLabel) {}
