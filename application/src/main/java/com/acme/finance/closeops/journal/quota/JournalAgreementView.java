package com.acme.finance.closeops.journal.quota;

/** How screens and exports show a journal agreement. */
public record JournalAgreementView(
        String code,
        String labelText,
        String invoiceRef,
        String minimumText,
        String amountText,
        String country,
        String checksum,
        String windowDays,
        String region,
        String endsAt,
        String maximum,
        String statusLabel) {}
