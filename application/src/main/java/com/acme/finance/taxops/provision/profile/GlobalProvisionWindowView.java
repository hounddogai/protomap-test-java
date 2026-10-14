package com.acme.finance.taxops.provision.profile;

/** How screens and exports show a global provision window. */
public record GlobalProvisionWindowView(
        String code,
        String name,
        String invoiceRef,
        String active,
        String marginText,
        String approved,
        String statusLabel) {}
