package com.acme.finance.taxops.taxlot.audit;

/** How screens and exports show a tax lot digest. */
public record TaxLotDigestView(
        String code,
        String name,
        String retries,
        String timezone,
        String minimum,
        String statusLabel) {}
