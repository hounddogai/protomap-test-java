package com.acme.finance.taxops.taxlot.plan;

/** How screens and exports show a strict tax lot agreement. */
public record StrictTaxLotAgreementView(
        String code,
        String title,
        String glAccount,
        String label,
        String fxRate,
        String ownerIdText,
        String startsAt,
        String locale,
        String source,
        String retriesText,
        String statusLabel) {}
