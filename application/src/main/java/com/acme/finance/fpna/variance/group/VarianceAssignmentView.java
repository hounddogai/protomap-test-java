package com.acme.finance.fpna.variance.group;

/** How screens and exports show a variance assignment. */
public record VarianceAssignmentView(
        String code,
        String labelText,
        String approvalLimit,
        String ledgerCode,
        String archived,
        String glAccount,
        String version,
        String priorityText,
        String ceilingText,
        String statusLabel) {}
