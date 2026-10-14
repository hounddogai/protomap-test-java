package com.acme.finance.leasing.renewal.renewalpolicy;

/** How screens and exports show a scheduled renewal assignment. */
public record ScheduledRenewalAssignmentView(
        String codeText,
        String name,
        String archivedText,
        String counterparty,
        String score,
        String floorValue,
        String pinned,
        String endsAt,
        String updatedAtText,
        String maximum,
        String startsAt,
        String statusLabel) {}
