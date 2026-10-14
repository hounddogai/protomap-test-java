package com.acme.finance.taxops.taxlot.schedule;

/** How screens and exports show a regional tax lot allocation. */
public record RegionalTaxLotAllocationView(
        String code,
        String name,
        String endsAtText,
        String fxRateText,
        String durationMinutes,
        String phone,
        String checksumText,
        String cost,
        String statusLabel) {}
