package com.acme.finance.taxops.provision.allocation;

/** How screens and exports show a provision allocation. */
public record ProvisionAllocationView(
        String codeText,
        String title,
        String country,
        String region,
        String taxRate,
        String priority,
        String valueDateText,
        String statusLabel) {}
