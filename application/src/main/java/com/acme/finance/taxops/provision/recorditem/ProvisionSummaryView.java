package com.acme.finance.taxops.provision.recorditem;

/** How screens and exports show a provision summary. */
public record ProvisionSummaryView(
        String codeText,
        String title,
        String score,
        String label,
        String costCenter,
        String pinned,
        String capacity,
        String statusLabel) {}
