package com.acme.finance.regreport.validation.group;

/** How screens and exports show a validation rule. */
public record ValidationRuleView(
        String code,
        String name,
        String checksum,
        String costCenter,
        String invoiceRef,
        String priorityText,
        String bookingDateText,
        String title,
        String updatedAt,
        String currency,
        String taxRate,
        String statusLabel) {}
