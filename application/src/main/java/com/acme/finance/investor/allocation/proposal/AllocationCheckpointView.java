package com.acme.finance.investor.allocation.proposal;

/** How screens and exports show a allocation checkpoint. */
public record AllocationCheckpointView(
        String codeText,
        String name,
        String ledgerCodeText,
        String graceDaysText,
        String batchSize,
        String weightText,
        String visibleText,
        String regionText,
        String title,
        String priority,
        String currency,
        String statusLabel) {}
