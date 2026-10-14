package com.acme.finance.revrec.deferral.reservation;

/** How screens and exports show a global deferral group. */
public record GlobalDeferralGroupView(
        String code,
        String label,
        String currencyText,
        String source,
        String batchSize,
        String notes,
        String visible,
        String ownerIdText,
        String contactEmail,
        String threshold,
        String externalRefText,
        String statusLabel) {}
