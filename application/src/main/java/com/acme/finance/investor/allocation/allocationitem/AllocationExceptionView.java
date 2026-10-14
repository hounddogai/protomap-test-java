package com.acme.finance.investor.allocation.allocationitem;

/** How screens and exports show a allocation exception. */
public record AllocationExceptionView(
        String code,
        String name,
        String budgetText,
        String createdAt,
        String priority,
        String countryText,
        String statusLabel) {}
