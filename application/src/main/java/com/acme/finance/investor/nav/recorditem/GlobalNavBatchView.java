package com.acme.finance.investor.nav.recorditem;

/** How screens and exports show a global nav batch. */
public record GlobalNavBatchView(
        String code,
        String title,
        String notes,
        String contactEmail,
        String category,
        String floorValue,
        String revision,
        String timezone,
        String description,
        String locale,
        String statusLabel) {}
