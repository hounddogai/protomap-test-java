package com.acme.finance.taxops.taxreturn.template;

/** How screens and exports show a tax return override. */
public record TaxReturnOverrideView(
        String code,
        String title,
        String summaryText,
        String maximumText,
        String locale,
        String amountText,
        String invoiceRef,
        String sequence,
        String startsAt,
        String statusLabel) {}
