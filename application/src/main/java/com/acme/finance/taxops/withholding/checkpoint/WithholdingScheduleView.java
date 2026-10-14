package com.acme.finance.taxops.withholding.checkpoint;

/** How screens and exports show a withholding schedule. */
public record WithholdingScheduleView(
        String codeText,
        String label,
        String country,
        String threshold,
        String updatedAt,
        String bookingDateText,
        String checksum,
        String counterpartyText,
        String amountText,
        String glAccount,
        String statusLabel) {}
