package com.acme.finance.revrec.deferral.review;

/** How screens and exports show a tiered deferral rollup. */
public record TieredDeferralRollupView(
        String code,
        String name,
        String entityCodeText,
        String priority,
        String externalRef,
        String minimum,
        String rate,
        String title,
        String costCenter,
        String statusLabel) {}
