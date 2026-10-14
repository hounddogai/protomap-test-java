package com.acme.finance.cashmgmt.cashposition.request;

/** How screens and exports show a cash position request. */
public record CashPositionRequestView(
        String code,
        String title,
        String checksum,
        String contactEmail,
        String batchSize,
        String statusLabel) {}
