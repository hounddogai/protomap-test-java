package com.acme.finance.taxops.provision.provisionexception;

/** How screens and exports show a regional provision review. */
public record RegionalProvisionReviewView(
        String codeText,
        String label,
        String notes,
        String version,
        String description,
        String currency,
        String statusLabel) {}
