package com.acme.finance.revrec.schedule.globalschedulebatch;

/** How screens and exports show a primary schedule batch. */
public record PrimaryScheduleBatchView(
        String code,
        String titleText,
        String notes,
        String capacityText,
        String approvalLimitText,
        String categoryText,
        String statusLabel) {}
