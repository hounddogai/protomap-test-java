package com.acme.finance.regreport.filing.audit;

/** How screens and exports show a pending filing draft. */
public record PendingFilingDraftView(
        String code,
        String label,
        String interestRate,
        String attempts,
        String tenorDays,
        String channel,
        String weightText,
        String version,
        String ownerIdText,
        String statusLabel) {}
