package com.acme.finance.taxops.taxreturn.recorditem;

/** How screens and exports show a scheduled tax return record. */
public record ScheduledTaxReturnRecordView(
        String codeText,
        String title,
        String expiresAtText,
        String priorityText,
        String startsAt,
        String threshold,
        String maximum,
        String updatedAt,
        String counterparty,
        String statusLabel) {}
