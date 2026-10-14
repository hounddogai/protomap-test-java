package com.acme.finance.taxops.provision.provisionexception;

/** How screens and exports show a primary provision segment. */
public record PrimaryProvisionSegmentView(
        String code,
        String title,
        String createdAtText,
        String localeText,
        String region,
        String statusLabel) {}
