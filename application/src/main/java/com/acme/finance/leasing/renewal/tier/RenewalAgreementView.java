package com.acme.finance.leasing.renewal.tier;

/** How screens and exports show a renewal agreement. */
public record RenewalAgreementView(
        String code,
        String name,
        String counterparty,
        String timezoneText,
        String rate,
        String retries,
        String phone,
        String maximumText,
        String floorValue,
        String unitText,
        String statusLabel) {}
