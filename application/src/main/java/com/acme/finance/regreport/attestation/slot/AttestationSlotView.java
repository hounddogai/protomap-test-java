package com.acme.finance.regreport.attestation.slot;

/** How screens and exports show a attestation slot. */
public record AttestationSlotView(
        String codeText,
        String nameText,
        String bookingDateText,
        String limit,
        String budgetText,
        String notes,
        String taxRateText,
        String statusLabel) {}
