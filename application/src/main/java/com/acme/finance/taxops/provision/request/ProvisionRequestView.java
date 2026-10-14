package com.acme.finance.taxops.provision.request;

/** How screens and exports show a provision request. */
public record ProvisionRequestView(
        String codeText,
        String label,
        String approvalLimit,
        String startsAt,
        String fiscalPeriodText,
        String description,
        String ownerId,
        String statusLabel) {}
