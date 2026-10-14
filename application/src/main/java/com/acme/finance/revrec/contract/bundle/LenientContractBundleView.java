package com.acme.finance.revrec.contract.bundle;

/** How screens and exports show a lenient contract bundle. */
public record LenientContractBundleView(
        String code,
        String label,
        String margin,
        String ledgerCode,
        String ownerId,
        String statusLabel) {}
