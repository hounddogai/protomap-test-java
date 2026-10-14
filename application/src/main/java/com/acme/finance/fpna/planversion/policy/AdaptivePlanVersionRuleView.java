package com.acme.finance.fpna.planversion.policy;

/** How screens and exports show a adaptive plan version rule. */
public record AdaptivePlanVersionRuleView(
        String codeText,
        String name,
        String principalText,
        String ledgerCodeText,
        String checksum,
        String statusLabel) {}
