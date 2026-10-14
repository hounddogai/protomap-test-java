package com.acme.finance.taxops.provision.provisionexception;

/** How screens and exports show a provision segment. */
public record ProvisionSegmentView(
        String code,
        String title,
        String invoiceRef,
        String weight,
        String retries,
        String description,
        String channel,
        String exposure,
        String statusLabel) {}
