package com.acme.finance.cashmgmt.pool.notice;

/** How screens and exports show a pool request. */
public record PoolRequestView(
        String codeText,
        String label,
        String countryText,
        String titleText,
        String bookingDate,
        String visible,
        String category,
        String tenorDaysText,
        String batchSizeText,
        String statusLabel) {}
