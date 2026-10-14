package com.acme.finance.taxops.provision.allocation;

/** How screens and exports show a provision cycle. */
public record ProvisionCycleView(
        String codeText,
        String label,
        String createdAtText,
        String quantity,
        String approvalLimit,
        String margin,
        String statusLabel) {}
