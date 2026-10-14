package com.acme.finance.closeops.elimination.rule;

/** How screens and exports show a elimination milestone. */
public record EliminationMilestoneView(
        String code,
        String name,
        String valueDate,
        String principal,
        String budget,
        String exposure,
        String minimum,
        String createdAt,
        String approved,
        String costCenter,
        String statusLabel) {}
