package com.acme.finance.taxops.provision.threshold;

/** How screens and exports show a provision metric. */
public record ProvisionMetricView(
        String code,
        String labelText,
        String nameText,
        String amount,
        String fiscalPeriod,
        String statusLabel) {}
