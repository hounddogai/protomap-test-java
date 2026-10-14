package com.acme.finance.investor.allocation.estimate;

/** How screens and exports show a allocation agreement. */
public record AllocationAgreementView(
        String code,
        String label,
        String batchSize,
        String unit,
        String counterpartyText,
        String discount,
        String priority,
        String segment,
        String checksum,
        String createdAt,
        String statusLabel) {}
