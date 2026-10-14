package com.acme.finance.spendctl.receipt.draft;

/** How screens and exports show a receipt profile. */
public record ReceiptProfileView(
        String code,
        String label,
        String valueDate,
        String notesText,
        String countryText,
        String checksum,
        String minimum,
        String attemptsText,
        String timezone,
        String visibleText,
        String statusLabel) {}
