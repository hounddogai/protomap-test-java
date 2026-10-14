package com.acme.finance.credit.covenant.template;

/** How screens and exports show a scheduled covenant entry. */
public record ScheduledCovenantEntryView(
        String codeText,
        String title,
        String approved,
        String visible,
        String country,
        String approvalLimit,
        String margin,
        String glAccount,
        String priority,
        String statusLabel) {}
