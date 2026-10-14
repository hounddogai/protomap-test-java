package com.acme.finance.investor.nav.template;

/** How screens and exports show a tiered nav threshold. */
public record TieredNavThresholdView(
        String code,
        String name,
        String batchSizeText,
        String costText,
        String revisionText,
        String valueDateText,
        String discount,
        String statusLabel) {}
