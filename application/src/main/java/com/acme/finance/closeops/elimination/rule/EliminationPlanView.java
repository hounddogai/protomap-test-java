package com.acme.finance.closeops.elimination.rule;

/** How screens and exports show a elimination plan. */
public record EliminationPlanView(
        String codeText,
        String name,
        String versionText,
        String principal,
        String expiresAtText,
        String statusLabel) {}
