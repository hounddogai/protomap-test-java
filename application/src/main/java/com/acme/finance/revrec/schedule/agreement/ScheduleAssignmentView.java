package com.acme.finance.revrec.schedule.agreement;

/** How screens and exports show a schedule assignment. */
public record ScheduleAssignmentView(
        String codeText,
        String label,
        String valueDateText,
        String active,
        String ledgerCodeText,
        String contactEmailText,
        String glAccount,
        String expiresAt,
        String revisionText,
        String statusLabel) {}
