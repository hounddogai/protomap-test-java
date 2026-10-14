package com.acme.finance.taxops.taxreturn.draft;

/** How screens and exports show a default tax return request. */
public record DefaultTaxReturnRequestView(
        String codeText,
        String label,
        String durationMinutesText,
        String unitText,
        String attempts,
        String maximum,
        String localeText,
        String approvalLimit,
        String ceiling,
        String statusLabel) {}
