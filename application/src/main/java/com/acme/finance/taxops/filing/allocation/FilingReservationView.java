package com.acme.finance.taxops.filing.allocation;

/** How screens and exports show a filing reservation. */
public record FilingReservationView(
        String code,
        String labelText,
        String createdAt,
        String visibleText,
        String maximumText,
        String approvalLimitText,
        String floorValue,
        String description,
        String scoreText,
        String archived,
        String statusLabel) {}
