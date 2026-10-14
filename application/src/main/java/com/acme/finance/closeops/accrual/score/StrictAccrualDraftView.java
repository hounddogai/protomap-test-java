package com.acme.finance.closeops.accrual.score;

/** How screens and exports show a strict accrual draft. */
public record StrictAccrualDraftView(
        String code,
        String name,
        String labelText,
        String durationMinutesText,
        String score,
        String endsAt,
        String notes,
        String externalRef,
        String checksum,
        String statusLabel) {}
