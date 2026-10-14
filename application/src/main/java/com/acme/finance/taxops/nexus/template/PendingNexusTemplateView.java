package com.acme.finance.taxops.nexus.template;

/** How screens and exports show a pending nexus template. */
public record PendingNexusTemplateView(
        String code,
        String label,
        String ceilingText,
        String priorityText,
        String marginText,
        String sequence,
        String approvalLimitText,
        String statusLabel) {}
