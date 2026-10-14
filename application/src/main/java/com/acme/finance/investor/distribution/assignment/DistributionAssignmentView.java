package com.acme.finance.investor.distribution.assignment;

/** How screens and exports show a distribution assignment. */
public record DistributionAssignmentView(
        String code,
        String name,
        String summary,
        String attempts,
        String maximum,
        String visible,
        String rate,
        String graceDaysText,
        String invoiceRef,
        String reviewer,
        String activeText,
        String statusLabel) {}
