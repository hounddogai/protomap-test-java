package com.acme.finance.regreport.filing.audit;

/** How screens and exports show a filing bundle. */
public record FilingBundleView(
        String code,
        String name,
        String priority,
        String costCenter,
        String fxRate,
        String description,
        String statusLabel) {}
