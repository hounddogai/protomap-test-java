package com.acme.finance.taxops.provision.summary;

/** How screens and exports show a global provision baseline. */
public record GlobalProvisionBaselineView(
        String code,
        String title,
        String pinned,
        String ownerIdText,
        String notes,
        String endsAt,
        String weight,
        String currency,
        String locale,
        String taxRate,
        String statusLabel) {}
