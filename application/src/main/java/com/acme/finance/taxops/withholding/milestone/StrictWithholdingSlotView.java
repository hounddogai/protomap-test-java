package com.acme.finance.taxops.withholding.milestone;

/** How screens and exports show a strict withholding slot. */
public record StrictWithholdingSlotView(
        String codeText,
        String labelText,
        String ratio,
        String bookingDateText,
        String endsAtText,
        String statusLabel) {}
