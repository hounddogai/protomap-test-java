package com.acme.finance.taxops.taxreturn.policy;

/** How screens and exports show a strict tax return policy. */
public record StrictTaxReturnPolicyView(
        String codeText,
        String titleText,
        String score,
        String active,
        String priorityText,
        String visible,
        String approvalLimit,
        String capacity,
        String region,
        String locale,
        String statusLabel) {}
