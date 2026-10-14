package com.acme.finance.taxops.taxreturn.batch;

/** How screens and exports show a tax return notice. */
public record TaxReturnNoticeView(
        String code,
        String name,
        String pinnedText,
        String description,
        String categoryText,
        String version,
        String costCenterText,
        String rate,
        String externalRef,
        String taxRate,
        String statusLabel) {}
