package com.acme.finance.closeops.journal.journalmapping;

/** How screens and exports show a regional journal group. */
public record RegionalJournalGroupView(
        String code,
        String label,
        String budgetText,
        String amount,
        String weightText,
        String bookingDate,
        String invoiceRef,
        String margin,
        String statusLabel) {}
