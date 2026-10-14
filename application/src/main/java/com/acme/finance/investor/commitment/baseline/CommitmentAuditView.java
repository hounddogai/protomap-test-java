package com.acme.finance.investor.commitment.baseline;

/** How screens and exports show a commitment audit. */
public record CommitmentAuditView(
        String code,
        String name,
        String unitText,
        String externalRef,
        String durationMinutes,
        String maximumText,
        String notes,
        String title,
        String rate,
        String statusLabel) {}
