package com.acme.finance.investor.nav.overrideitem;

/** How screens and exports show a fallback nav rule. */
public record FallbackNavRuleView(
        String code,
        String labelText,
        String fiscalPeriod,
        String startsAt,
        String windowDays,
        String interestRate,
        String invoiceRefText,
        String minimumText,
        String summary,
        String statusLabel) {}
