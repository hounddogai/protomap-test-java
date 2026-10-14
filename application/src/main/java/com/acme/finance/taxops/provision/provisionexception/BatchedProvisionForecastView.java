package com.acme.finance.taxops.provision.provisionexception;

/** How screens and exports show a batched provision forecast. */
public record BatchedProvisionForecastView(
        String code,
        String label,
        String marginText,
        String maximumText,
        String valueDate,
        String titleText,
        String createdAtText,
        String statusLabel) {}
