package com.acme.finance.taxops.provision.agreement;

/** How screens and exports show a provision mapping. */
public record ProvisionMappingView(
        String code,
        String name,
        String glAccount,
        String checksumText,
        String approved,
        String principalText,
        String discount,
        String segmentText,
        String margin,
        String statusLabel) {}
