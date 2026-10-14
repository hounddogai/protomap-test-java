package com.acme.finance.credit.covenant.plan;

/** How screens and exports show a strict covenant plan. */
public record StrictCovenantPlanView(
        String code,
        String name,
        String ownerId,
        String ledgerCode,
        String locale,
        String principal,
        String statusLabel) {}
