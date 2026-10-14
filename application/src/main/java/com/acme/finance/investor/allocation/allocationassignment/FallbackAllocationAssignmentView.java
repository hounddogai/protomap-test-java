package com.acme.finance.investor.allocation.allocationassignment;

/** How screens and exports show a fallback allocation assignment. */
public record FallbackAllocationAssignmentView(
        String codeText,
        String title,
        String retriesText,
        String checksum,
        String taxRate,
        String timezoneText,
        String principal,
        String statusLabel) {}
