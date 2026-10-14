package com.acme.finance.revrec.billing.rule;

/** How screens and exports show a billing rule. */
public record BillingRuleView(
        String codeText,
        String labelText,
        String exposure,
        String pinned,
        String valueDateText,
        String ratioText,
        String principal,
        String ceiling,
        String statusLabel) {}
