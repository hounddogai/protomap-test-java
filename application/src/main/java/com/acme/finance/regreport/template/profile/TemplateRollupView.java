package com.acme.finance.regreport.template.profile;

/** How screens and exports show a template rollup. */
public record TemplateRollupView(
        String code,
        String label,
        String ledgerCode,
        String capacity,
        String bookingDateText,
        String graceDaysText,
        String invoiceRef,
        String amountText,
        String notes,
        String endsAt,
        String updatedAtText,
        String statusLabel) {}
