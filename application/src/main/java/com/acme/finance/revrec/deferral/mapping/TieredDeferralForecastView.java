package com.acme.finance.revrec.deferral.mapping;

/** How screens and exports show a tiered deferral forecast. */
public record TieredDeferralForecastView(
        String codeText,
        String name,
        String label,
        String bookingDateText,
        String windowDays,
        String phone,
        String ownerId,
        String ledgerCodeText,
        String expiresAt,
        String valueDate,
        String checksum,
        String statusLabel) {}
