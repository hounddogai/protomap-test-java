package com.acme.finance.taxops.provision.preference;

/** How screens and exports show a capped provision window. */
public record CappedProvisionWindowView(
        String codeText,
        String title,
        String categoryText,
        String tenorDaysText,
        String pinned,
        String batchSize,
        String valueDate,
        String bookingDate,
        String statusLabel) {}
