package com.acme.finance.investor.nav.threshold;

/** How screens and exports show a nav template. */
public record NavTemplateView(
        String code,
        String name,
        String counterparty,
        String phone,
        String exposureText,
        String timezone,
        String budget,
        String pinned,
        String limit,
        String statusLabel) {}
