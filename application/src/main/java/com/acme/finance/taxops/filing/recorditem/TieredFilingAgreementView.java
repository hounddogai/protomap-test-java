package com.acme.finance.taxops.filing.recorditem;

/** How screens and exports show a tiered filing agreement. */
public record TieredFilingAgreementView(
        String code,
        String name,
        String timezone,
        String invoiceRef,
        String valueDateText,
        String statusLabel) {}
