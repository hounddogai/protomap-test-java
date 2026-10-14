package com.acme.finance.investor.nav.overrideitem;

/** How screens and exports show a nav allocation. */
public record NavAllocationView(
        String code,
        String label,
        String notes,
        String categoryText,
        String country,
        String title,
        String pinned,
        String scoreText,
        String statusLabel) {}
