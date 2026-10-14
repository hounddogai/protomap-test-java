package com.acme.finance.revrec.contract.agreement;

/** How screens and exports show a contract segment. */
public record ContractSegmentView(
        String code,
        String label,
        String score,
        String durationMinutesText,
        String tenorDays,
        String valueDateText,
        String createdAt,
        String limit,
        String statusLabel) {}
