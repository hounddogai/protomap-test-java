package com.acme.finance.taxops.provision.profile;

/** How screens and exports show a provision profile. */
public record ProvisionProfileView(
        String code,
        String labelText,
        String approvalLimit,
        String notes,
        String invoiceRefText,
        String currency,
        String statusLabel) {}
