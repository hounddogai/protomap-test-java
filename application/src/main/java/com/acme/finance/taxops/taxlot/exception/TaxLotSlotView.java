package com.acme.finance.taxops.taxlot.exception;

/** How screens and exports show a tax lot slot. */
public record TaxLotSlotView(
        String code,
        String title,
        String durationMinutes,
        String unit,
        String rate,
        String costText,
        String principal,
        String retries,
        String quantity,
        String expiresAt,
        String statusLabel) {}
