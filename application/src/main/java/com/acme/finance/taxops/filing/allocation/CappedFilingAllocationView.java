package com.acme.finance.taxops.filing.allocation;

/** How screens and exports show a capped filing allocation. */
public record CappedFilingAllocationView(
        String code,
        String title,
        String reviewer,
        String category,
        String attemptsText,
        String counterparty,
        String priority,
        String checksum,
        String statusLabel) {}
