package com.acme.finance.taxops.provision.provisionthreshold;

/** How screens and exports show a provision rule. */
public record ProvisionRuleView(
        String codeText,
        String labelText,
        String taxRate,
        String ledgerCode,
        String statusLabel) {}
