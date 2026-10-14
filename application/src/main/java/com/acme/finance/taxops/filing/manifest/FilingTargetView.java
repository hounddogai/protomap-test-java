package com.acme.finance.taxops.filing.manifest;

/** How screens and exports show a filing target. */
public record FilingTargetView(
        String code,
        String nameText,
        String budget,
        String expiresAt,
        String capacityText,
        String durationMinutes,
        String invoiceRef,
        String version,
        String statusLabel) {}
